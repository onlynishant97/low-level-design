package com.lld;

public class SingletonBillPugh {
    private SingletonBillPugh(){}

    private static class SingletonHolder{
        private static final SingletonBillPugh INSTANCE = new SingletonBillPugh();

        public static SingletonBillPugh getInstance(){
            return INSTANCE;
        }
    }
}
