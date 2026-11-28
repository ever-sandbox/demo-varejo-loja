using Loja.LojaCore;
using Xunit;

public class GreetingTests
{
    [Theory]
    [InlineData("Ana", "Olá, Ana!")]
    [InlineData("  Bia ", "Olá, Bia!")]
    [InlineData("", "Olá!")]
    public void Greets(string name, string expected) => Assert.Equal(expected, Greeting.For(name));
}
