package com.hancu.student.learning.common.util;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.iv.RandomIvGenerator;

import java.util.Scanner;

/**
 * Jasypt 密码加密工具
 * 用于生成配置文件中的加密密码
 * 
 * 使用方法:
 * 1. 运行此类的 main 方法
 * 2. 输入加密密钥 (与 application.yml 中 jasypt.encryptor.password 一致)
 * 3. 输入需要加密的明文密码
 * 4. 将输出的密文复制到配置文件中，格式为: ENC(密文)
 */
public class JasyptEncryptor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========== Jasypt 密码加密工具 ==========");
        System.out.println();
        
        // 输入加密密钥
        System.out.print("请输入加密密钥 (secret key): ");
        String secretKey = scanner.nextLine();
        
        // 创建加密器 (使用与配置文件一致的算法)
        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        encryptor.setPassword(secretKey);
        encryptor.setAlgorithm("PBEWITHHMACSHA512ANDAES_256");
        encryptor.setIvGenerator(new RandomIvGenerator());
        
        System.out.println();
        System.out.println("输入 'exit' 退出程序");
        System.out.println();
        
        while (true) {
            System.out.print("请输入需要加密的明文密码: ");
            String plainText = scanner.nextLine();
            
            if ("exit".equalsIgnoreCase(plainText)) {
                break;
            }
            
            if (plainText == null || plainText.trim().isEmpty()) {
                System.out.println("密码不能为空！");
                continue;
            }
            
            // 加密
            String encryptedText = encryptor.encrypt(plainText);
            
            System.out.println();
            System.out.println("---------- 加密结果 ----------");
            System.out.println("明文: " + plainText);
            System.out.println("密文: " + encryptedText);
            System.out.println("配置文件格式: ENC(" + encryptedText + ")");
            System.out.println("------------------------------");
            System.out.println();
            
            // 验证解密
            String decryptedText = encryptor.decrypt(encryptedText);
            System.out.println("解密验证: " + (plainText.equals(decryptedText) ? "✓ 通过" : "✗ 失败"));
            System.out.println();
        }
        
        scanner.close();
        System.out.println("程序已退出");
    }
}
