package com.example.workonPrograms;

import org.checkerframework.checker.units.qual.s;

public record Mutable() {
    public static void main(String[] args) {
        StringBuilder original = new StringBuilder("Maruthi");
         StringBuilder modified = original.append("Suzuki");
        System.out.println(original);
        System.out.println(modified);
        
    }
}
