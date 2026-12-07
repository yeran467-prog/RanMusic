package com.ranmusic.app;
import android.app.Activity;import android.os.Bundle;import android.webkit.*;import android.content.Intent;import android.net.Uri;
public class MainActivity extends Activity{
 WebView w; ValueCallback<Uri[]> cb; static final int REQ=77;
 public void onCreate(Bundle b){super.onCreate(b);w=new WebView(this);setContentView(w);WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);s.setMediaPlaybackRequiresUserGesture(false);
 w.setWebChromeClient(new WebChromeClient(){public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams p){if(cb!=null)cb.onReceiveValue(null);cb=c;try{startActivityForResult(p.createIntent(),REQ);return true;}catch(Exception e){cb=null;return false;}}});w.loadUrl("file:///android_asset/index.html");}
 protected void onActivityResult(int q,int result,Intent d){super.onActivityResult(q,result,d);if(q==REQ&&cb!=null){cb.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result,d));cb=null;}}
 public void onBackPressed(){if(w!=null&&w.canGoBack())w.goBack();else super.onBackPressed();}
}