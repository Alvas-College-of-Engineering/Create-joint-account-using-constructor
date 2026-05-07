<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>VaultBank</title>
  <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:wght@600&family=DM+Sans:wght@400;500&display=swap" rel="stylesheet">
  <style>
    * { box-sizing: border-box; margin: 0; padding: 0; }
    body { background: linear-gradient(135deg,#0d1b2a,#1a1a2e); font-family:'DM Sans',sans-serif;
           min-height:100vh; display:flex; align-items:center; justify-content:center; color:#f0f0f0; }
    .card { background:linear-gradient(135deg,#16213e,#0f3460); border:1px solid rgba(201,168,76,0.3);
            border-radius:20px; padding:3rem; text-align:center; max-width:420px; width:90%; }
    h1 { font-family:'Playfair Display',serif; color:#f0d080; font-size:36px; margin-bottom:8px; }
    p  { color:#a0a8b8; margin-bottom:2rem; }
    .btn { display:block; padding:0.85rem; border-radius:10px; font-size:15px;
           font-weight:500; text-decoration:none; margin-bottom:1rem; cursor:pointer; border:none; }
    .btn-gold { background:linear-gradient(135deg,#b8860b,#f0d080); color:#0d1b2a; }
    .btn-outline { background:transparent; border:1px solid rgba(201,168,76,0.4); color:#f0d080; }
    .btn:hover { opacity:0.9; transform:translateY(-1px); }
    input { width:100%; background:rgba(255,255,255,0.07); border:1px solid rgba(255,255,255,0.12);
            border-radius:8px; padding:0.7rem 1rem; color:#f0f0f0; font-size:15px; outline:none;
            margin-bottom:1rem; }
  </style>
</head>
<body>
<div class="card">
  <div style="font-size:48px;margin-bottom:1rem">🏦</div>
  <h1>VaultBank</h1>
  <p>Premium Joint Banking System</p>

  <a href="createAccount.jsp" class="btn btn-gold">+ Open Joint Account</a>

  <hr style="border-color:rgba(255,255,255,0.1);margin:1.5rem 0">
  <p style="margin-bottom:1rem;font-size:13px">Already have an account?</p>
  <form action="dashboard.jsp" method="get">
    <input type="text" name="acc" placeholder="Enter Account Number (e.g. JA-2025-001)" required>
    <button class="btn btn-outline" type="submit">View Dashboard →</button>
  </form>
</div>
</body>
</html>