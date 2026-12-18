package org.nltechtrainings.executors;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class TestMain {
    static void main() throws ExecutionException, InterruptedException {
        CompletableFuture<String> customerFuture =
                CompletableFuture.supplyAsync(() -> {
                    return "Rahul";
                });

        CompletableFuture<String> orderFuture =
                CompletableFuture.supplyAsync(() -> {
                    return "Order #101";
                });

        CompletableFuture<String> result =
                customerFuture.thenCombine(
                        orderFuture,
                        (customer, order) ->
                                customer + " placed " + order
                );

        System.out.println(result.join());
    }
}
