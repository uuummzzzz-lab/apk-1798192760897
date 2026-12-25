package com.c3xy.web;
import android.app.Activity;import android.content.Intent;import android.net.Uri;import android.os.Bundle;import android.webkit.*;
public class MainActivity extends Activity{WebView w;ValueCallback<Uri[]> cb;
protected void onCreate(Bundle b){super.onCreate(b);

getWindow().getDecorView().setSystemUiVisibility(5894);
requestPermissions(new String[]{"android.permission.CAMERA","android.permission.WRITE_EXTERNAL_STORAGE"},1);
w=new WebView(this);setContentView(w);WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);
w.setWebViewClient(new WebViewClient(){public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){String u=r.getUrl().toString();
if(u.startsWith("file:")||(u.startsWith("http")&&!u.contains("tiktok.com")&&!u.contains("whatsapp.com")))return false;
try{startActivity(u.startsWith("intent:")?Intent.parseUri(u,1):new Intent(Intent.ACTION_VIEW,r.getUrl()));}catch(Exception e){}return true;}});
w.setWebChromeClient(new WebChromeClient(){public void onPermissionRequest(PermissionRequest r){r.grant(r.getResources());}
public void onGeolocationPermissionsShowPrompt(String o,GeolocationPermissions.Callback c){c.invoke(o,true,false);}
public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams p){if(cb!=null)cb.onReceiveValue(null);cb=c;startActivityForResult(p.createIntent(),2);return true;}});
w.loadUrl("file:///android_asset/index.html");}
protected void onActivityResult(int q,int res,Intent d){if(q==2&&cb!=null){cb.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(res,d));cb=null;}}
public void onBackPressed(){if(w.canGoBack())w.goBack();else super.onBackPressed();}}