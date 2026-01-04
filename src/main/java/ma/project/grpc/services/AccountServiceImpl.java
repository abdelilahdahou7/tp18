package ma.project.grpc.services;

import io.grpc.stub.StreamObserver;
import ma.project.grpc.entities.Account;
import ma.project.grpc.repositories.AccountRepository;
import ma.project.grpc.stubs.*;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import java.util.stream.Collectors;

@GrpcService
public class AccountServiceImpl extends AccountServiceGrpc.AccountServiceImplBase {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public void getAccount(GetAccountRequest request, StreamObserver<ma.project.grpc.stubs.Account> responseObserver) {
        Account account = accountRepository.findById(request.getId()).orElse(null);

        if (account != null) {
            ma.project.grpc.stubs.Account accountResponse = mapToProto(account);
            responseObserver.onNext(accountResponse);
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(new RuntimeException("Account not found"));
        }
    }

    @Override
    public void getAccounts(GetAccountsRequest request, StreamObserver<GetAccountsResponse> responseObserver) {
        List<Account> accounts = accountRepository.findAll();
        List<ma.project.grpc.stubs.Account> protoAccounts = accounts.stream()
                .map(this::mapToProto)
                .collect(Collectors.toList());

        GetAccountsResponse response = GetAccountsResponse.newBuilder()
                .addAllAccounts(protoAccounts)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void createAccount(CreateAccountRequest request,
            StreamObserver<ma.project.grpc.stubs.Account> responseObserver) {
        Account account = Account.builder()
                .id(UUID.randomUUID().toString())
                .balance(request.getBalance())
                .type(request.getType())
                .creationDate(new Date().toString())
                .build();

        Account savedAccount = accountRepository.save(account);

        responseObserver.onNext(mapToProto(savedAccount));
        responseObserver.onCompleted();
    }

    @Override
    public void deleteAccount(DeleteAccountRequest request, StreamObserver<DeleteAccountResponse> responseObserver) {
        if (accountRepository.existsById(request.getId())) {
            accountRepository.deleteById(request.getId());
            DeleteAccountResponse response = DeleteAccountResponse.newBuilder()
                    .setMessage("Account deleted successfully")
                    .build();
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(new RuntimeException("Account not found"));
        }
    }

    private ma.project.grpc.stubs.Account mapToProto(Account account) {
        return ma.project.grpc.stubs.Account.newBuilder()
                .setId(account.getId())
                .setBalance(account.getBalance())
                .setCreationDate(account.getCreationDate())
                .setType(account.getType())
                .build();
    }
}
