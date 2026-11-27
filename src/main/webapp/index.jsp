<!DOCTYPE html>
<html>
<head>
    <title>Button Example</title>
    <link rel="stylesheet"  href="<%= application.getContextPath() %>/Css/style.css">
</head>
<body>

    <button>Click Me</button>

<form
action ="<%=application.getContextPath()%>/faah" method="post">
<button
type="submit">Submit</button>
<input name="message"type="text" placeholder="enter text here "/>

</form>
</body>
</html>