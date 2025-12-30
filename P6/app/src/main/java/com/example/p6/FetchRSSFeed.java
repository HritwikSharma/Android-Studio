package com.example.p6;

import android.os.AsyncTask;
import android.util.Xml;

import org.xmlpull.v1.XmlPullParser;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
public class FetchRSSFeed extends AsyncTask<Void, Void, List<String>> {
    private Exception exception;
    @Override
    protected List<String> doInBackground(Void... voids){
        List<String> rssTitles = new ArrayList<>();
    }
    try{
        URL url=  new URL("https://rss.app/feeds/dGyrO1dRm0nJbfGo.xml");
        HttpURLConnection connection=(HttpURLConnection) url.openConnection();
        InputStream inputStream=connection.getInputStream();

        XmlPullParser parser= Xml.newPullParser();
        parser.setInput(inputStream,null);

        int evenType = parser.getEventType();
        boolean insideItem = false;

        while (evenType != XmlPullParser.END_DOCUMENT){
            if (evenType==XmlPullParser.START_TAG && parse.)
        }
    }
}
