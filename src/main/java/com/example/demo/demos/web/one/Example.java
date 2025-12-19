package com.example.demo.demos.web.one;


import lombok.experimental.Delegate;

public class Example {

    //    interface MyInterface {
//        void someMethod();
//    }



    @Delegate
    private final MyInterface delegate = new MyInterface() {
        @Override
        public void someMethod() {
            System.out.println("Delegate method");
        }
    };


    public static void main(String[] args) {
        Example example = new Example();
        example.someMethod();  // 调用委托的方法

    }
}
