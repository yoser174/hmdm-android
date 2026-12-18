package com.hmdm.launcher.util;

import android.util.Log;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

public class FileUtils {

    public static String loadFileAsString(String filePath) throws java.io.IOException {
        StringBuffer fileData = new StringBuffer();
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filePath), "UTF-8"));
        char[] buf = new char[1024];
        int numRead=0;
        while((numRead=reader.read(buf)) != -1){
            String readData = String.valueOf(buf, 0, numRead);
            fileData.append(readData);
        }
        reader.close();
        return fileData.toString();
    }

    public static String loadStreamAsString(InputStreamReader inputStreamReader) {
        StringBuffer fileData = new StringBuffer();
        try {
            BufferedReader reader = new BufferedReader(inputStreamReader);
            char[] buf = new char[1024];
            int numRead = 0;
            while ((numRead = reader.read(buf)) != -1) {
                String readData = String.valueOf(buf, 0, numRead);
                fileData.append(readData);
            }
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return fileData.toString();
    }

    public static boolean writeStringToFile(String fileName, String fileContent, boolean overwrite) {
        try {
            File f = new File(fileName);
            if (f.exists() && !overwrite) {
                return true;
            }
            FileOutputStream fos = new FileOutputStream(f);
            fos.write(fileContent.getBytes());
            fos.close();
            return true;
        } catch (Exception e) {
            Log.w("FileUtils", "Failed to write content to " + fileName, e);
            return false;
        }
    }
}
