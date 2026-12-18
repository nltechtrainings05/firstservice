package org.nltechtrainings.streamapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {
    static void main() {
        int size = 10000;
        List<Integer> nums = new ArrayList<>(size);

        Random random = new Random();
        for(int i=0; i<size; i++){
            nums.add(random.nextInt(100));
        }

        //System.out.println(nums);

        long sequenceStart = System.currentTimeMillis();
        int sum1 = nums.stream().map(i-> {
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return i*2;
        }).mapToInt(i-> i).sum();
        long sequenceEnd = System.currentTimeMillis();

        long parallelStart = System.currentTimeMillis();
        int sum2 = nums.parallelStream().map(i-> {
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return i*2;
        }).mapToInt(i-> i).sum();
        long parallelEnd = System.currentTimeMillis();

        System.out.println(sum1 + " || " + sum2);
        System.out.println((sequenceEnd-sequenceStart) + "||" + (parallelEnd-parallelStart));
    }
}
