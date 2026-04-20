package com.va.week13.dao;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

//SHA-256 produces a 64 char hex string for any input
public class Sha256Hashing {
	
	public String getSha256(String input) {
		try {
			//get a messageDigest instance configured for SHA 256
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			
			//hash the input bytes, this returns a byte array of length 32
			byte[] messageDigest = md.digest(input.getBytes());
			
			//convert the byte array to +BigInt to print it as hex
			BigInteger no = new BigInteger(1, messageDigest);
			
			//turn the BigInteger into a hex string
			String hashtext = no.toString(16);
			
			//add padding if hex string is shorter than 64 char
			while (hashtext.length() < 64) {
				hashtext = "0" + hashtext;
			}
			
			return hashtext;
			
		} catch (NoSuchAlgorithmException e) {
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			
			throw new RuntimeException(e);
		}
	}
}
