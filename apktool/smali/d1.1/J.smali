.class public final Ld1/J;
.super Ld1/I;
.source "SourceFile"


# static fields
.field public static final q:Ld1/N;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    invoke-static {}, Ld1/w;->f()Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ld1/N;->b(Landroid/view/View;Landroid/view/WindowInsets;)Ld1/N;

    move-result-object v0

    sput-object v0, Ld1/J;->q:Ld1/N;

    return-void
.end method

.method public constructor <init>(Ld1/N;Landroid/view/WindowInsets;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ld1/I;-><init>(Ld1/N;Landroid/view/WindowInsets;)V

    return-void
.end method


# virtual methods
.method public final d(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public f(I)LX0/c;
    .locals 1

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-static {p1}, Ld1/M;->a(I)I

    move-result p1

    invoke-static {v0, p1}, Ld1/w;->r(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, LX0/c;->c(Landroid/graphics/Insets;)LX0/c;

    move-result-object p1

    return-object p1
.end method

.method public g(I)LX0/c;
    .locals 1

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-static {p1}, Ld1/M;->a(I)I

    move-result p1

    invoke-static {v0, p1}, Ld1/w;->d(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, LX0/c;->c(Landroid/graphics/Insets;)LX0/c;

    move-result-object p1

    return-object p1
.end method

.method public o(I)Z
    .locals 1

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-static {p1}, Ld1/M;->a(I)I

    move-result p1

    invoke-static {v0, p1}, Ld1/w;->o(Landroid/view/WindowInsets;I)Z

    move-result p1

    return p1
.end method
