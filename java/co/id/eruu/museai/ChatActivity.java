package co.id.eruu.museai;

import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.*;
import android.app.*;
import android.os.*;
import android.view.*;
import android.view.View.*;
import android.widget.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.webkit.*;
import android.animation.*;
import android.view.animation.*;
import java.io.*;
import java.util.*;
import java.util.regex.*;
import java.text.*;
import org.json.*;
import android.widget.LinearLayout;
import android.widget.ImageView;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class ChatActivity extends AppCompatActivity {
	
	private LinearLayout linear1;
	private LinearLayout linear2;
	private LinearLayout linear_webview;
	private ImageView imageview1;
	private LinearLayout linear4;
	private ImageView imageview2;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.chat);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		linear2 = findViewById(R.id.linear2);
		linear_webview = findViewById(R.id.linear_webview);
		imageview1 = findViewById(R.id.imageview1);
		linear4 = findViewById(R.id.linear4);
		imageview2 = findViewById(R.id.imageview2);
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
	}
	
	private void initializeLogic() {
		final String cookieStr = getIntent().getStringExtra("cookie");
		final String museUrl = "https://muse.ai";
		
		chatWebView = new android.webkit.WebView(this);
		final android.webkit.CookieManager cm = android.webkit.CookieManager.getInstance();
		
		cm.setAcceptCookie(true);
		if (android.os.Build.VERSION.SDK_INT >= 21) {
			    cm.setAcceptThirdPartyCookies(chatWebView, true);
		}
		
		android.webkit.WebSettings s = chatWebView.getSettings();
		s.setJavaScriptEnabled(true);
		s.setDomStorageEnabled(true);
		s.setDatabaseEnabled(true);
		s.setAllowFileAccess(true);
		s.setAllowContentAccess(true);
		s.setLoadWithOverviewMode(true);
		s.setUseWideViewPort(true);
		s.setMediaPlaybackRequiresUserGesture(false);
		s.setMixedContentMode(android.webkit.WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE);
		
		chatWebView.setWebViewClient(new android.webkit.WebViewClient() {
			    @Override
			    public void onPageFinished(android.webkit.WebView view, String url) {
				        super.onPageFinished(view, url);
				        cm.flush();
				    }
		});
		
		chatWebView.setWebChromeClient(new android.webkit.WebChromeClient() {
			    @Override
			    public void onPermissionRequest(final android.webkit.PermissionRequest request) {
				        runOnUiThread(new Runnable() {
					            @Override
					            public void run() {
						                if (android.os.Build.VERSION.SDK_INT >= 23) {
							                    String[] resources = request.getResources();
							                    java.util.ArrayList<String> needed = new java.util.ArrayList<>();
							                    for (String r : resources) {
								                        if (android.webkit.PermissionRequest.RESOURCE_AUDIO_CAPTURE.equals(r)
								                                && checkSelfPermission(android.Manifest.permission.RECORD_AUDIO)
								                                != android.content.pm.PackageManager.PERMISSION_GRANTED) {
									                            needed.add(android.Manifest.permission.RECORD_AUDIO);
									                        }
								                    }
							                    if (!needed.isEmpty()) {
								                        requestPermissions(needed.toArray(new String[0]), 1003);
								                        request.deny();
								                        return;
								                    }
							                }
						                request.grant(request.getResources());
						            }
					        });
				    }
			
			    @Override
			    public boolean onShowFileChooser(
			            android.webkit.WebView v,
			            android.webkit.ValueCallback<android.net.Uri[]> callback,
			            android.webkit.WebChromeClient.FileChooserParams params) {
				
				        android.view.View root = getWindow().getDecorView();
				        Object old = root.getTag();
				        if (old instanceof android.webkit.ValueCallback) {
					            ((android.webkit.ValueCallback<android.net.Uri[]>) old).onReceiveValue(null);
					        }
				        root.setTag(callback);
				
				        try {
					            android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_GET_CONTENT);
					            intent.addCategory(android.content.Intent.CATEGORY_OPENABLE);
					            intent.setType("*/*");
					            intent.putExtra(
					                android.content.Intent.EXTRA_ALLOW_MULTIPLE,
					                params.getMode() == android.webkit.WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE
					            );
					            startActivityForResult(android.content.Intent.createChooser(intent, "Pilih file"), 1001);
					        } catch (Exception e) {
					            root.setTag(null);
					            callback.onReceiveValue(null);
					            return false;
					        }
				        return true;
				    }
		});
		
		// Minta izin mic di awal jika belum diizinkan
		if (android.os.Build.VERSION.SDK_INT >= 23) {
			    if (checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
				        requestPermissions(new String[]{ android.Manifest.permission.RECORD_AUDIO }, 1003);
				    }
		}
		
		linear_webview.removeAllViews();
		linear_webview.addView(
		    chatWebView,
		    new android.widget.LinearLayout.LayoutParams(
		        android.view.ViewGroup.LayoutParams.MATCH_PARENT,
		        android.view.ViewGroup.LayoutParams.MATCH_PARENT
		    )
		);
		
		// Bersihkan cookie lama, tunggu selesai, lalu pasang cookie akun terpilih & load muse.ai
		if (android.os.Build.VERSION.SDK_INT >= 21) {
			    cm.removeAllCookies(new android.webkit.ValueCallback<Boolean>() {
				        @Override
				        public void onReceiveValue(Boolean value) {
					            if (cookieStr != null && !cookieStr.trim().isEmpty()) {
						                String[] cookies = cookieStr.split(";");
						                for (String c : cookies) {
							                    String trimmed = c.trim();
							                    if (!trimmed.isEmpty()) {
								                        cm.setCookie(museUrl, trimmed + "; Path=/; Secure");
								                    }
							                }
						            }
					            cm.flush();
					            chatWebView.loadUrl(museUrl);
					        }
				    });
		} else {
			    cm.removeAllCookie();
			    if (cookieStr != null && !cookieStr.trim().isEmpty()) {
				        String[] cookies = cookieStr.split(";");
				        for (String c : cookies) {
					            String trimmed = c.trim();
					            if (!trimmed.isEmpty()) {
						                cm.setCookie(museUrl, trimmed + "; Path=/; Secure");
						            }
					        }
				    }
			    cm.flush();
			    chatWebView.loadUrl(museUrl);
		}
		
	}
	
	@Override
	public void onBackPressed() {
		if (chatWebView != null && chatWebView.canGoBack()) {
			    chatWebView.goBack();
		}
		// Kalau tidak ada history WebView, sengaja dikosongkan
		// supaya tombol kembali HP tidak bisa balik ke MainActivity
		
	}
	
	@Override
	public void onDestroy() {
		super.onDestroy();
		if (chatWebView != null) {
			    chatWebView.stopLoading();
			    chatWebView.destroy();
			    chatWebView = null;
		}
	}
	public void _var_chat() {
	}
	private android.webkit.WebView chatWebView;
	
	@Override
	protected void onActivityResult(int requestCode, int resultCode, android.content.Intent data) {
		    super.onActivityResult(requestCode, resultCode, data);
		    if (requestCode != 1001) return;
		
		    android.view.View root = getWindow().getDecorView();
		    Object tag = root.getTag();
		    root.setTag(null);
		    if (!(tag instanceof android.webkit.ValueCallback)) return;
		
		    android.webkit.ValueCallback<android.net.Uri[]> cb =
		        (android.webkit.ValueCallback<android.net.Uri[]>) tag;
		
		    if (resultCode != RESULT_OK || data == null) {
			        cb.onReceiveValue(null);
			        return;
			    }
		
		    android.net.Uri[] results = null;
		    if (data.getClipData() != null) {
			        int count = data.getClipData().getItemCount();
			        results = new android.net.Uri[count];
			        for (int i = 0; i < count; i++) {
				            results[i] = data.getClipData().getItemAt(i).getUri();
				        }
			    } else if (data.getData() != null) {
			        results = new android.net.Uri[]{ data.getData() };
			    }
		    cb.onReceiveValue(results);
	}
	{
		
	}
	
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}