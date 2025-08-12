package com.logic.houserent.service;

import com.logic.houserent.domain.House;
import com.logic.houserent.utils.Utility;

/**
 * HouseService.java [业务层]
 * 1.响应HouseView的调用
 * 2.完成对房屋信息的各种操作(增删改查CRUD)
 */
public class HouseService {
    private House[] houses;
    private int houseNums = 1;//记录当前有多少个房子信息
    private int idCounter = 1;//记录当前id增长到哪个值

    //构造器
    public HouseService(int size) {
        houses = new House[size];
        //测试方法创建测试对象
        houses[0] = new House(1, "jack", "12345", "海淀", 2000, "未出租");
    }

    //findById方法 返回House对象或者null
    public House findById(int findId) {
        for (int i = 0; i < houseNums; i++) {
            if (findId == houses[i].getId()) {
                return houses[i];
            }
        }

        return null;
    }

    //del方法 删除一个房屋信息
    public boolean del(int delId) {
        //应当先找到删除的房屋信息对应的下标
        //注意 下标和房屋编号不是一回事
        int index = -1;
        for (int i = 0; i < houseNums; i++) {
            if (delId == houses[i].getId()) {//要删除的房屋id 是数组下标为i的元素
                index = i;
            }
        }

        if (index == -1) {
            return false;
        }

        //如果找到 思路分析 后面的信息覆盖前面的信息 然后后面的信息置空
        for (int i = index; i < houseNums - 1; i++) {
            houses[i] = houses[i + 1];
        }
        houses[--houseNums] = null;//把当有存在的房屋信息的最后一个置空null
        return true;
    }

    //add方法 添加新对象 返回boolean
    public boolean add(House newHouse) {
        //判断是否还可以继续添加(暂时不考虑数组扩容的问题)
//        if (houseNums == houses.length) {
//            System.out.println("数组已满，不能再添加...");
//            return false;
//        }
        //添加房屋列表自动扩容逻辑
        if (houseNums >= houses.length) {
            System.out.println("扩张房屋列表...");
            House[] addHouse = new House[houses.length + 1];
            for (int i = 0; i < houses.length; i++) {
                addHouse[i] = houses[i];
            }
            addHouse[addHouse.length - 1] = newHouse;
            houses = addHouse;
        }
        //把newHouse对象加入到房屋列表 新增一个房屋
        houses[houseNums++] = newHouse;
        //设计一个id自增长 然后更新newHouse的id
        newHouse.setId(++idCounter);
        return true;
    }

    public House[] list() {
        return houses;
    }
}
