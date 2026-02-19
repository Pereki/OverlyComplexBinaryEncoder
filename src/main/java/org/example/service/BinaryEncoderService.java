package org.example.service;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BinaryEncoderService {
        public String encode(String text) {
            byte[] encodedData = text.getBytes();
            return IntStream.range(0, encodedData.length).mapToObj(i -> Integer.toBinaryString(encodedData[i])).collect(Collectors.joining());

        }
}
