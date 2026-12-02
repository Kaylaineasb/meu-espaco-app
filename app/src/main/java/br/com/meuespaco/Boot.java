package br.com.meuespaco;
import android.content.*;
public class Boot extends BroadcastReceiver {public void onReceive(Context c,Intent i){MainActivity.schedule(c,c.getSharedPreferences("data",0).getString("state","{}"));}}
