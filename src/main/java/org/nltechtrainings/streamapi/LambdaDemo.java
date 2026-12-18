package org.nltechtrainings.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LambdaDemo {
    static void main() {
        List<String> namesList = Arrays.asList("NLTech", "Java", "StreamAPI");
        List<String> upperCaseNames = namesList
                .stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
    }
}
