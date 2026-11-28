namespace Loja.LojaCore;

public static class Greeting
{
    public static string For(string name) =>
        string.IsNullOrWhiteSpace(name) ? "Olá!" : $"Olá, {name.Trim()}!";
}
