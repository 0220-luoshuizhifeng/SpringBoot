package com.example.demo;

import java.io.*;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class JavaDay01 {
    public static void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        int lineNo=0;
        ArrayList<String> names=new ArrayList<>();
        List<Integer> scores=new ArrayList<>();
        while (sc.hasNextLine()){
            String line = sc.nextLine().trim();
            if (line.isEmpty())break;
            lineNo++;

            String[] parts = line.split("\\s+");
            if (parts.length != 2) {
                System.out.println("第" + lineNo + "行格式错误，跳过");
                continue;
            }
            try {
                int score =Integer.parseInt(parts[1]);
                names.add(parts[0]);
                scores.add(score);
            }catch (NumberFormatException e){
                System.out.println("第"+lineNo+"行成绩非法，跳过");
            }

        }
        write(names,scores);
        read();
        /*int num=0;//总人数
        for (String s:names){
            num++;
        }
        int ave=0;
        int max=0;//最大值
        int flag=0;//算平均
        for (Integer i:scores) {
            ave=ave+i;
            if (i>max){
                max=i;
            }
            flag++;
        }
        System.out.println("一共考试："+num+"有效成绩:"+flag+"平均分:"+(ave/flag)+"最高分："+max);*/
    }
    public static void write(List<String> names,List<Integer> scores) throws IOException {
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("scores.txt", StandardCharsets.UTF_8));) {
            int flag = 0;
            for (String s : names) {
                bufferedWriter.write(s);
                Integer i = scores.get(flag);
                String s1 = " " + String.valueOf(i);
                bufferedWriter.write(s1);
                bufferedWriter.newLine();
                flag++;
            }
        }
        }
    public static void read()throws IOException{
        BufferedReader bufferedReader = new BufferedReader(new FileReader("scores.txt", StandardCharsets.UTF_8));
        String line;
        int count=0,sum=0,max=0;
        while((line=bufferedReader.readLine())!=null){
            String[] parts= line.split(" ");
            int score=Integer.parseInt(parts[1]);
            System.out.println(parts[0]+": "+score);
            count++;sum+=score;max=Math.max(max,score);
        }
        double avg=(double) (sum / count);
        if (count!=0) {
            System.out.println("平均分：" + avg + " 最高分：" + max);
        }
    }
}
