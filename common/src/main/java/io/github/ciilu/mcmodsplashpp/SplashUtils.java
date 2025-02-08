package io.github.ciilu.mcmodsplashpp;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SplashUtils {
    private final Logger LOGGER = LoggerFactory.getLogger(SplashUtils.class);

    public String getOnlineSplash() {
        try {
            URL url = new URL("https://mcmod.cn/");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setReadTimeout(1000);
            connection.setRequestMethod("GET");
            int responseCode = connection.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                String inputLine;
                StringBuilder content = new StringBuilder();
                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }
                in.close();
                String htmlContent = content.toString();
                Pattern pattern = Pattern.compile("<div class=\"shadow\">(.+?)</div>");
                Matcher matcher = pattern.matcher(htmlContent);
                if (matcher.find()) {
                    this.LOGGER.info("成功从 MC百科 主页获取标语：{}", matcher.group(1));
                    return matcher.group(1);
                } else {
                    this.LOGGER.warn("无法从 MC百科 主页提取标语，请联系作者");
                    return null;
                }
            } else {
                this.LOGGER.warn("无法从 MC百科 主页提取标语，状态码 {}", responseCode);
                return null;
            }
        } catch (Exception e) {
            this.LOGGER.warn("无法从 MC百科 主页获取标语，错误：{}", e.toString());
        }
        return null;
    }

}
