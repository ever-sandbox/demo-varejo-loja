using Acme.Core;

var app = WebApplication.CreateBuilder(args).Build();
app.MapGet("/", (string? nome) => Greeting.For(nome ?? ""));
app.MapGet("/health", () => Results.Ok(new { status = "ok" }));
app.Run();
