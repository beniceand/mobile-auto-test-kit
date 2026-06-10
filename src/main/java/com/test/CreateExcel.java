package com.test;

import com.alibaba.excel.EasyExcel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CreateExcel {
    public static void main(String[] args) {
        String filePath = "testcase.xlsx";
        List<List<String>> data = new ArrayList<>();
        data.add(Arrays.asList("用例编号", "测试模块", "测试场景", "测试步骤"));
        data.add(Arrays.asList("TC001", "车载中控-蓝牙连接", "蓝牙耳机配对连接", "进入蓝牙设置->搜索设备->选择耳机->确认配对"));
        data.add(Arrays.asList("TC002", "车载中控-蓝牙连接", "蓝牙自动重连", "断开蓝牙后重新靠近车辆->验证自动连接"));
        data.add(Arrays.asList("TC003", "车载中控-媒体播放", "蓝牙音乐播放控制", "通过方向盘按键控制播放/暂停/切歌"));
        data.add(Arrays.asList("TC004", "车载中控-导航", "导航语音播报", "启动导航->验证语音播报正常->调整音量"));
        data.add(Arrays.asList("TC005", "蓝牙耳机-基础功能", "耳机配对模式", "长按功能键5秒->进入配对模式->确认指示灯闪烁"));
        data.add(Arrays.asList("TC006", "蓝牙耳机-通话功能", "接听/挂断电话", "来电时按功能键接听->通话结束按功能键挂断"));
        data.add(Arrays.asList("TC007", "蓝牙耳机-降噪功能", "主动降噪开关", "开启ANC降噪->播放音乐->验证降噪效果"));
        data.add(Arrays.asList("TC008", "蓝牙耳机-电量显示", "电量低提醒", "放电至20%以下->验证低电量提示音"));
        data.add(Arrays.asList("TC009", "车载中控-空调控制", "温度调节", "进入空调界面->调节温度至26度->确认空调启动"));
        data.add(Arrays.asList("TC010", "车载中控-屏幕显示", "屏幕亮度调节", "进入设置->调节亮度->验证屏幕亮度变化"));
        EasyExcel.write(filePath).sheet("测试用例").doWrite(data);
        System.out.println("Excel文件创建成功");
    }
}