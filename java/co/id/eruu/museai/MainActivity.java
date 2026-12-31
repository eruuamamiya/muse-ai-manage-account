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
import java.util.HashMap;
import java.util.ArrayList;
import android.widget.LinearLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Intent;
import android.net.Uri;
import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.graphics.Typeface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.DialogFragment;

public class MainActivity extends AppCompatActivity {
	
	private HashMap<String, Object> map = new HashMap<>();
	
	private ArrayList<HashMap<String, Object>> account_list = new ArrayList<>();
	
	private LinearLayout linear_main;
	private LinearLayout linear2;
	private LinearLayout linear5;
	private LinearLayout linear6;
	private LinearLayout linear7;
	private ImageView imageview1;
	private LinearLayout linear4;
	private LinearLayout linear3;
	private TextView textview_title;
	private TextView textview_subtitle;
	private GridView gridview1;
	private LinearLayout linear_add;
	private TextView textview_add;
	
	private Intent i = new Intent();
	private SharedPreferences sp;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.main);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear_main = findViewById(R.id.linear_main);
		linear2 = findViewById(R.id.linear2);
		linear5 = findViewById(R.id.linear5);
		linear6 = findViewById(R.id.linear6);
		linear7 = findViewById(R.id.linear7);
		imageview1 = findViewById(R.id.imageview1);
		linear4 = findViewById(R.id.linear4);
		linear3 = findViewById(R.id.linear3);
		textview_title = findViewById(R.id.textview_title);
		textview_subtitle = findViewById(R.id.textview_subtitle);
		gridview1 = findViewById(R.id.gridview1);
		linear_add = findViewById(R.id.linear_add);
		textview_add = findViewById(R.id.textview_add);
		sp = getSharedPreferences("muse_accounts", Activity.MODE_PRIVATE);
		
		gridview1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				String selectedCookie = account_list.get((int)_position).get("cookie").toString();
				String selectedId = account_list.get((int)_position).get("id").toString();
				
				android.content.Intent intent_chat = new android.content.Intent();
				intent_chat.setClass(getApplicationContext(), ChatActivity.class);
				intent_chat.putExtra("cookie", selectedCookie);
				intent_chat.putExtra("profile_id", selectedId);
				startActivity(intent_chat);
				
			}
		});
		
		linear_add.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				float d = getResources().getDisplayMetrics().density;
				int dp8 = (int) (8 * d);
				int dp12 = (int) (12 * d);
				int dp16 = (int) (16 * d);
				int dp20 = (int) (20 * d);
				int dp24 = (int) (24 * d);
				
				android.widget.LinearLayout card = new android.widget.LinearLayout(MainActivity.this);
				card.setOrientation(android.widget.LinearLayout.VERTICAL);
				card.setGravity(android.view.Gravity.CENTER_HORIZONTAL);
				card.setPadding(dp24, dp24, dp24, dp16);
				android.graphics.drawable.GradientDrawable cardBg = new android.graphics.drawable.GradientDrawable();
				cardBg.setCornerRadius(24 * d);
				cardBg.setColor(0xFF1F1F1F);
				cardBg.setStroke((int) (1.5f * d), 0xFF333333);
				card.setBackground(cardBg);
				
				android.widget.TextView tvTitle = new android.widget.TextView(MainActivity.this);
				tvTitle.setText("Tambah Akun Muse");
				tvTitle.setTextColor(0xFFFFFFFF);
				tvTitle.setTextSize(18);
				tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
				tvTitle.setGravity(android.view.Gravity.CENTER);
				card.addView(tvTitle);
				
				android.widget.TextView tvSub = new android.widget.TextView(MainActivity.this);
				tvSub.setText("Login untuk menyimpan sesi akun Muse");
				tvSub.setTextColor(0xFF9E9E9E);
				tvSub.setTextSize(12);
				tvSub.setGravity(android.view.Gravity.CENTER);
				android.widget.LinearLayout.LayoutParams subLp = new android.widget.LinearLayout.LayoutParams(
				    android.view.ViewGroup.LayoutParams.MATCH_PARENT,
				    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
				);
				subLp.topMargin = dp8 / 2;
				subLp.bottomMargin = dp20;
				tvSub.setLayoutParams(subLp);
				card.addView(tvSub);
				
				android.widget.Button btnLogin = new android.widget.Button(MainActivity.this);
				btnLogin.setText("Login Akun");
				btnLogin.setAllCaps(false);
				btnLogin.setTextColor(0xFFFFFFFF);
				btnLogin.setTextSize(14);
				btnLogin.setTypeface(null, android.graphics.Typeface.BOLD);
				android.graphics.drawable.GradientDrawable loginBg = new android.graphics.drawable.GradientDrawable();
				loginBg.setCornerRadius(14 * d);
				loginBg.setColor(0xFF2196F3);
				btnLogin.setBackground(loginBg);
				btnLogin.setLayoutParams(new android.widget.LinearLayout.LayoutParams(
				    android.view.ViewGroup.LayoutParams.MATCH_PARENT,
				    (int) (46 * d)
				));
				card.addView(btnLogin);
				
				android.widget.TextView btnCancel = new android.widget.TextView(MainActivity.this);
				btnCancel.setText("Batal");
				btnCancel.setTextColor(0xFF888888);
				btnCancel.setTextSize(13);
				btnCancel.setGravity(android.view.Gravity.CENTER);
				btnCancel.setPadding(dp16, dp12, dp16, dp8 / 2);
				card.addView(btnCancel);
				
				final android.app.AlertDialog chooseDialog = new android.app.AlertDialog.Builder(MainActivity.this)
				    .setView(card)
				    .setCancelable(true)
				    .create();
				
				if (chooseDialog.getWindow() != null) {
					    chooseDialog.getWindow().setBackgroundDrawable(
					        new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT)
					    );
				}
				
				btnLogin.setOnClickListener(new android.view.View.OnClickListener() {
					    @Override
					    public void onClick(android.view.View v) {
						        chooseDialog.dismiss();
						        android.content.Intent i = new android.content.Intent();
						        i.setClass(getApplicationContext(), LoginActivity.class);
						        startActivity(i);
						    }
				});
				
				btnCancel.setOnClickListener(new android.view.View.OnClickListener() {
					    @Override
					    public void onClick(android.view.View v) {
						        chooseDialog.dismiss();
						    }
				});
				
				chooseDialog.show();
				
			}
		});
	}
	
	private void initializeLogic() {
		String lastCrash = sp.getString("last_crash", "");
		if (!lastCrash.isEmpty()) {
			    sp.edit().remove("last_crash").commit();
			    new android.app.AlertDialog.Builder(this)
			        .setTitle("Crash Log")
			        .setMessage(lastCrash)
			        .setPositiveButton("OK", null)
			        .show();
		}
		Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
			    @Override
			    public void uncaughtException(Thread t, Throwable e) {
				        String err = android.util.Log.getStackTraceString(e);
				        sp.edit().putString("last_crash", err).commit();
				        android.os.Process.killProcess(android.os.Process.myPid());
				    }
		});
		
		gridview1.setNumColumns((int)2);
		gridview1.setVerticalSpacing((int)12);
		gridview1.setHorizontalSpacing((int)12);
		gridview1.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);
		gridview1.setAdapter(new Gridview1Adapter(account_list));
		_load_accounts();
		_uix();
	}
	
	@Override
	public void onResume() {
		super.onResume();
		if (sp.getBoolean("pending_has_new", false)) {
			    final String newId = sp.getString("pending_profile_id", "");
			    final String newCookie = sp.getString("pending_cookie", "");
			    final String newAvatar = sp.getString("pending_avatar", "");
			
			    sp.edit().putBoolean("pending_has_new", false).commit();
			
			    float d = getResources().getDisplayMetrics().density;
			    int dp8 = (int) (8 * d);
			    int dp12 = (int) (12 * d);
			    int dp16 = (int) (16 * d);
			    int dp20 = (int) (20 * d);
			    int dp24 = (int) (24 * d);
			
			    // Container card utama (gelap rounded)
			    android.widget.LinearLayout card = new android.widget.LinearLayout(this);
			    card.setOrientation(android.widget.LinearLayout.VERTICAL);
			    card.setGravity(android.view.Gravity.CENTER_HORIZONTAL);
			    card.setPadding(dp24, dp24, dp24, dp20);
			    android.graphics.drawable.GradientDrawable cardBg = new android.graphics.drawable.GradientDrawable();
			    cardBg.setCornerRadius(24 * d);
			    cardBg.setColor(0xFF1F1F1F);
			    cardBg.setStroke((int) (1.5f * d), 0xFF333333);
			    card.setBackground(cardBg);
			
			    // Badge kecil "AKUN BARU"
			    android.widget.TextView tvBadge = new android.widget.TextView(this);
			    tvBadge.setText("AKUN MUSE TERSIMPAN");
			    tvBadge.setTextColor(0xFF64B5F6);
			    tvBadge.setTextSize(10);
			    tvBadge.setTypeface(null, android.graphics.Typeface.BOLD);
			    tvBadge.setPadding(dp12, dp8 / 2, dp12, dp8 / 2);
			    android.graphics.drawable.GradientDrawable badgeBg = new android.graphics.drawable.GradientDrawable();
			    badgeBg.setCornerRadius(50 * d);
			    badgeBg.setColor(0xFF182A3D);
			    tvBadge.setBackground(badgeBg);
			    android.widget.LinearLayout.LayoutParams badgeLp = new android.widget.LinearLayout.LayoutParams(
			        android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
			        android.view.ViewGroup.LayoutParams.WRAP_CONTENT
			    );
			    badgeLp.bottomMargin = dp16;
			    tvBadge.setLayoutParams(badgeLp);
			    card.addView(tvBadge);
			
			    // Ring biru di sekitar foto profil bulat
			    android.widget.FrameLayout avatarRing = new android.widget.FrameLayout(this);
			    int ringSize = (int) (88 * d);
			    android.widget.LinearLayout.LayoutParams ringLp = new android.widget.LinearLayout.LayoutParams(ringSize, ringSize);
			    ringLp.bottomMargin = dp16;
			    avatarRing.setLayoutParams(ringLp);
			    int ringPad = (int) (3 * d);
			    avatarRing.setPadding(ringPad, ringPad, ringPad, ringPad);
			    android.graphics.drawable.GradientDrawable ringBg = new android.graphics.drawable.GradientDrawable();
			    ringBg.setShape(android.graphics.drawable.GradientDrawable.OVAL);
			    ringBg.setColor(0xFF2196F3);
			    avatarRing.setBackground(ringBg);
			
			    android.widget.ImageView imgPreview = new android.widget.ImageView(this);
			    imgPreview.setLayoutParams(new android.widget.FrameLayout.LayoutParams(
			        android.view.ViewGroup.LayoutParams.MATCH_PARENT,
			        android.view.ViewGroup.LayoutParams.MATCH_PARENT
			    ));
			    if (!newAvatar.isEmpty()) {
				        loadCircleImage(newAvatar, imgPreview);
				    }
			    avatarRing.addView(imgPreview);
			    card.addView(avatarRing);
			
			    // Judul & subtitle
			    android.widget.TextView tvTitle = new android.widget.TextView(this);
			    tvTitle.setText("Kasih Nama Akun");
			    tvTitle.setTextColor(0xFFFFFFFF);
			    tvTitle.setTextSize(18);
			    tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
			    tvTitle.setGravity(android.view.Gravity.CENTER);
			    card.addView(tvTitle);
			
			    android.widget.TextView tvSub = new android.widget.TextView(this);
			    tvSub.setText("Biar gampang dibedain saat ganti akun");
			    tvSub.setTextColor(0xFF9E9E9E);
			    tvSub.setTextSize(12);
			    tvSub.setGravity(android.view.Gravity.CENTER);
			    android.widget.LinearLayout.LayoutParams subLp = new android.widget.LinearLayout.LayoutParams(
			        android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
			        android.view.ViewGroup.LayoutParams.WRAP_CONTENT
			    );
			    subLp.topMargin = dp8 / 2;
			    subLp.bottomMargin = dp16;
			    tvSub.setLayoutParams(subLp);
			    card.addView(tvSub);
			
			    // Input nama rounded gelap
			    final android.widget.EditText etNama = new android.widget.EditText(this);
			    etNama.setHint("Contoh: Muse Utama, Akun Kerja...");
			    etNama.setHintTextColor(0xFF757575);
			    etNama.setTextColor(0xFFFFFFFF);
			    etNama.setTextSize(14);
			    etNama.setSingleLine(true);
			    etNama.setPadding(dp16, dp12, dp16, dp12);
			    android.graphics.drawable.GradientDrawable etBg = new android.graphics.drawable.GradientDrawable();
			    etBg.setCornerRadius(14 * d);
			    etBg.setColor(0xFF2B2B2B);
			    etBg.setStroke((int) (1 * d), 0xFF404040);
			    etNama.setBackground(etBg);
			    android.widget.LinearLayout.LayoutParams etLp = new android.widget.LinearLayout.LayoutParams(
			        android.view.ViewGroup.LayoutParams.MATCH_PARENT,
			        android.view.ViewGroup.LayoutParams.WRAP_CONTENT
			    );
			    etLp.bottomMargin = dp20;
			    etNama.setLayoutParams(etLp);
			    card.addView(etNama);
			
			    // Tombol Simpan (biru rounded penuh)
			    android.widget.Button btnSave = new android.widget.Button(this);
			    btnSave.setText("Simpan Akun");
			    btnSave.setAllCaps(false);
			    btnSave.setTextColor(0xFFFFFFFF);
			    btnSave.setTextSize(14);
			    btnSave.setTypeface(null, android.graphics.Typeface.BOLD);
			    android.graphics.drawable.GradientDrawable btnBg = new android.graphics.drawable.GradientDrawable();
			    btnBg.setCornerRadius(14 * d);
			    btnBg.setColor(0xFF2196F3);
			    btnSave.setBackground(btnBg);
			    android.widget.LinearLayout.LayoutParams btnLp = new android.widget.LinearLayout.LayoutParams(
			        android.view.ViewGroup.LayoutParams.MATCH_PARENT,
			        (int) (46 * d)
			    );
			    btnSave.setLayoutParams(btnLp);
			    card.addView(btnSave);
			
			    // Tombol Batal (teks tipis)
			    android.widget.TextView btnCancel = new android.widget.TextView(this);
			    btnCancel.setText("Batal");
			    btnCancel.setTextColor(0xFF888888);
			    btnCancel.setTextSize(13);
			    btnCancel.setGravity(android.view.Gravity.CENTER);
			    btnCancel.setPadding(dp16, dp12, dp16, dp8 / 2);
			    card.addView(btnCancel);
			
			    final android.app.AlertDialog dialog = new android.app.AlertDialog.Builder(this)
			        .setView(card)
			        .setCancelable(false)
			        .create();
			
			    if (dialog.getWindow() != null) {
				        dialog.getWindow().setBackgroundDrawable(
				            new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT)
				        );
				    }
			
			    btnSave.setOnClickListener(new android.view.View.OnClickListener() {
				        @Override
				        public void onClick(android.view.View v) {
					            String label = etNama.getText().toString().trim();
					            if (label.isEmpty()) label = "Akun Muse";
					
					            try {
						                org.json.JSONArray arr = new org.json.JSONArray(sp.getString("accounts_list", "[]"));
						                org.json.JSONObject item = new org.json.JSONObject();
						                item.put("id", newId);
						                item.put("name", label);
						                item.put("status", "Ready");
						                item.put("profileimage", newAvatar);
						                item.put("cookie", newCookie);
						                item.put("updated_at", System.currentTimeMillis());
						                arr.put(item);
						                sp.edit().putString("accounts_list", arr.toString()).commit();
						            } catch (Exception e) {}
					
					            sp.edit()
					              .remove("pending_profile_id")
					              .remove("pending_cookie")
					              .remove("pending_avatar")
					              .commit();
					
					            dialog.dismiss();
					            _load_accounts();
					        }
				    });
			
			    btnCancel.setOnClickListener(new android.view.View.OnClickListener() {
				        @Override
				        public void onClick(android.view.View v) {
					            sp.edit()
					              .remove("pending_profile_id")
					              .remove("pending_cookie")
					              .remove("pending_avatar")
					              .commit();
					            dialog.dismiss();
					        }
				    });
			
			    dialog.show();
		}
		
	}
	public void _uix() {
		textview_title.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/ggmono.ttf"), 1);
		textview_subtitle.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/ggmono.ttf"), 1);
		textview_add.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/ggmono.ttf"), 1);
		linear5.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)15, (int)2, 0xFF1F1F1F, 0xFF1F1F1F));
		linear_add.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)20, (int)2, 0xFF1F1F1F, 0xFF0277BD));
	}
	
	
	public void _load_accounts() {
		account_list.clear();
		try {
			    org.json.JSONArray arr = new org.json.JSONArray(sp.getString("accounts_list", "[]"));
			    for (int i = 0; i < arr.length(); i++) {
				        org.json.JSONObject obj = arr.getJSONObject(i);
				        HashMap<String, Object> map = new HashMap<>();
				        map.put("id", obj.optString("id", ""));
				        map.put("name", obj.optString("name", "Akun Muse"));
				        map.put("status", obj.optString("status", "Ready"));
				        map.put("profileimage", obj.optString("profileimage", ""));
				        map.put("cookie", obj.optString("cookie", ""));
				        account_list.add(map);
				    }
		} catch (Exception e) {}
		((android.widget.BaseAdapter) gridview1.getAdapter()).notifyDataSetChanged();
		
	}
	
	
	public void _img_helper() {
	}
	private static final java.util.HashMap<String, android.graphics.Bitmap> avatarCache = new java.util.HashMap<>();
	
	private void loadCircleImage(final String urlStr, final android.widget.ImageView target) {
		    if (urlStr == null || urlStr.trim().isEmpty() || target == null) return;
		    target.setTag(urlStr);
		
		    android.graphics.Bitmap cached = avatarCache.get(urlStr);
		    if (cached != null) {
			        target.setImageBitmap(cached);
			        return;
			    }
		
		    new Thread(new Runnable() {
			        @Override
			        public void run() {
				            android.graphics.Bitmap circle = null;
				            try {
					                java.net.URL u = new java.net.URL(urlStr);
					                java.net.HttpURLConnection conn = (java.net.HttpURLConnection) u.openConnection();
					                conn.setConnectTimeout(10000);
					                conn.setReadTimeout(10000);
					                conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Android)");
					                java.io.InputStream is = conn.getInputStream();
					                android.graphics.Bitmap raw = android.graphics.BitmapFactory.decodeStream(is);
					                is.close();
					                conn.disconnect();
					
					                if (raw != null) {
						                    int size = Math.min(raw.getWidth(), raw.getHeight());
						                    int x = (raw.getWidth() - size) / 2;
						                    int y = (raw.getHeight() - size) / 2;
						                    android.graphics.Bitmap sq = android.graphics.Bitmap.createBitmap(raw, x, y, size, size);
						                    if (sq != raw) raw.recycle();
						
						                    int outSize = Math.min(size, 256);
						                    android.graphics.Bitmap scaled = android.graphics.Bitmap.createScaledBitmap(sq, outSize, outSize, true);
						                    if (scaled != sq) sq.recycle();
						
						                    circle = android.graphics.Bitmap.createBitmap(outSize, outSize, android.graphics.Bitmap.Config.ARGB_8888);
						                    android.graphics.Canvas canvas = new android.graphics.Canvas(circle);
						                    android.graphics.Paint paint = new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
						                    paint.setShader(new android.graphics.BitmapShader(
						                        scaled,
						                        android.graphics.Shader.TileMode.CLAMP,
						                        android.graphics.Shader.TileMode.CLAMP
						                    ));
						                    float r = outSize / 2f;
						                    canvas.drawCircle(r, r, r, paint);
						                    scaled.recycle();
						
						                    avatarCache.put(urlStr, circle);
						                }
					            } catch (Exception e) {}
				
				            final android.graphics.Bitmap finalBmp = circle;
				            runOnUiThread(new Runnable() {
					                @Override
					                public void run() {
						                    if (finalBmp != null && urlStr.equals(target.getTag())) {
							                        target.setImageBitmap(finalBmp);
							                    }
						                }
					            });
				        }
			    }).start();
	}
	{
		
	}
	
	public class Gridview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Gridview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = (LayoutInflater) getBaseContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.account_item, null);
			}
			
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final LinearLayout linear_account = _view.findViewById(R.id.linear_account);
			final ImageView imageview_icon = _view.findViewById(R.id.imageview_icon);
			final TextView textview_name = _view.findViewById(R.id.textview_name);
			final TextView textview_status = _view.findViewById(R.id.textview_status);
			
			textview_name.setText(_data.get((int)_position).get("name").toString());
			textview_status.setText(_data.get((int)_position).get("status").toString());
			loadCircleImage(_data.get((int)_position).get("profileimage").toString(), imageview_icon);
			linear_account.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)16, (int)2, 0xFF1F1F1F, 0xFF303030));
			
			return _view;
		}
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