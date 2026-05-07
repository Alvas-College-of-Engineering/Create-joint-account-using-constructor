<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Create Joint Account</title>
  <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:wght@600&family=DM+Sans:wght@400;500&display=swap" rel="stylesheet">
  <style>
    * { box-sizing:border-box; margin:0; padding:0; }
    body { background:linear-gradient(135deg,#0d1b2a,#1a1a2e); font-family:'DM Sans',sans-serif;
           min-height:100vh; display:flex; align-items:center; justify-content:center; color:#f0f0f0; }
    .card { background:linear-gradient(135deg,#16213e,#0f3460); border:1px solid rgba(201,168,76,0.3);
            border-radius:20px; padding:2.5rem; max-width:480px; width:90%; }
    .top-bar { height:3px; background:linear-gradient(90deg,#c9a84c,#f0d080,#c9a84c);
               border-radius:20px 20px 0 0; margin:-2.5rem -2.5rem 2rem; }
    h2 { font-family:'Playfair Display',serif; color:#f0d080; font-size:24px; margin-bottom:1.5rem; }
    label { font-size:12px; color:#a0a8b8; text-transform:uppercase; letter-spacing:1px;
            display:block; margin-bottom:5px; }
    input { width:100%; background:rgba(255,255,255,0.07); border:1px solid rgba(255,255,255,0.12);
            border-radius:8px; padding:0.7rem 1rem; color:#f0f0f0; font-size:15px; outline:none;
            margin-bottom:1.2rem; }
    input:focus { border-color:rgba(201,168,76,0.5); }
    .btn { width:100%; padding:0.85rem; border:none; border-radius:10px; font-size:15px;
           font-weight:500; cursor:pointer; background:linear-gradient(135deg,#b8860b,#f0d080);
           color:#0d1b2a; }
    .btn:hover { opacity:0.9; }
    .err { background:rgba(230,57,70,0.15); border:1px solid rgba(230,57,70,0.4);
           color:#e63946; padding:0.75rem; border-radius:8px; margin-bottom:1rem; font-size:13px; }
    .back { color:#a0a8b8; font-size:13px; text-decoration:none; display:inline-block; margin-bottom:1rem; }
  </style>
</head>
<body>
<div class="card">
  <div class="top-bar"></div>
  <a href="index.jsp" class="back">← Back</a>
  <h2>🏦 Open Joint Account</h2>

  <% String error = (String) request.getAttribute("error");
     if (error != null) { %><div class="err"><%= error %></div><% } %>

  <form action="createAccount" method="post">
    <label>Account Number</label>
    <input type="text" name="accountNumber" placeholder="e.g. JA-2025-001" required>

    <label>Account Holder 1 Name</label>
    <input type="text" name="holder1Name" placeholder="Full name" required>

    <label>Account Holder 2 Name</label>
    <input type="text" name="holder2Name" placeholder="Full name" required>

    <label>Initial Balance (₹)</label>
    <input type="number" name="initialBalance" placeholder="e.g. 50000" min="0" step="0.01" required>

    <button class="btn" type="submit">Create Account →</button>
  </form>
</div>
</body>
</html>