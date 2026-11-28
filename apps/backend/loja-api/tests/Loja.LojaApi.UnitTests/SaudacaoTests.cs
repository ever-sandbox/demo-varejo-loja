using Loja.LojaCore;
using Xunit;

public class SaudacaoTests
{
    [Fact]
    public void SaudacaoPadrao() => Assert.Equal("Olá!", Greeting.For(""));
}
