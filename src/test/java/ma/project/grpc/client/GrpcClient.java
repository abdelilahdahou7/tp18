package ma.project.grpc.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import ma.project.grpc.stubs.AccountServiceGrpc;
import ma.project.grpc.stubs.CreateAccountRequest;
import ma.project.grpc.stubs.GetAccountsRequest;
import ma.project.grpc.stubs.GetAccountsResponse;
import ma.project.grpc.stubs.Account;

public class GrpcClient {
    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090)
                .usePlaintext()
                .build();

        AccountServiceGrpc.AccountServiceBlockingStub stub = AccountServiceGrpc.newBlockingStub(channel);

        System.out.println("--- Creating Account ---");
        CreateAccountRequest createRequest = CreateAccountRequest.newBuilder()
                .setBalance(15000)
                .setType("EPARGNE")
                .build();
        Account createdAccount = stub.createAccount(createRequest);
        System.out.println("Created Account: " + createdAccount);

        System.out.println("--- Listing Accounts ---");
        GetAccountsResponse accountsResponse = stub.getAccounts(GetAccountsRequest.newBuilder().build());
        accountsResponse.getAccountsList().forEach(System.out::println);

        channel.shutdown();
    }
}
