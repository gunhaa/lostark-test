package com.lostark.test.controller;

import lombok.Getter;

@Getter
public class Test {
    private int id;
    private String msg;

    public Test(int id, String msg) {
        this.id = id;
        this.msg = msg;
    }
}
