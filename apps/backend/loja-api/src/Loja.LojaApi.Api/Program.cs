using Loja.LojaCore;

var builder = WebApplication.CreateBuilder(args);
var app = builder.Build();

app.MapGet("/health", (HttpResponse response) =>
{
    response.Headers.CacheControl = "no-store"; // health nunca vem de cache intermediário
    return Results.Ok(new { status = "ok" });
});
app.MapGet("/v1/saudacoes", (string? nome) => Results.Ok(new { mensagem = Greeting.For(nome ?? "") }));
app.MapGet("/versao", () => Results.Ok(new { servico = "loja-api", preview = "poc 3" }));

app.Run();

// Exposto para os testes de integração (WebApplicationFactory).
public partial class Program;
