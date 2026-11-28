using System.Net.Http.Json;
using Microsoft.AspNetCore.Mvc.Testing;
using Xunit;

// Sobe a API em memória e confere o contrato api/v1/openapi.yaml.
public class ApiTests(WebApplicationFactory<Program> factory) : IClassFixture<WebApplicationFactory<Program>>
{
    private readonly HttpClient _client = factory.CreateClient();

    [Fact]
    public async Task HealthRespondeOk()
    {
        var body = await _client.GetFromJsonAsync<Dictionary<string, string>>("/health");
        Assert.Equal("ok", body!["status"]);
    }

    [Fact]
    public async Task SaudacaoV1UsaONome()
    {
        var body = await _client.GetFromJsonAsync<Dictionary<string, string>>("/v1/saudacoes?nome=Ana");
        Assert.Equal("Olá, Ana!", body!["mensagem"]);
    }
}
