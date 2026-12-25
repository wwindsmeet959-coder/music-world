.class public final Ld1/D;
.super Ld1/C;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ld1/C;-><init>()V

    return-void
.end method

.method public constructor <init>(Ld1/N;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ld1/C;-><init>(Ld1/N;)V

    return-void
.end method


# virtual methods
.method public c(ILX0/c;)V
    .locals 1

    iget-object v0, p0, Ld1/C;->c:Landroid/view/WindowInsets$Builder;

    invoke-static {p1}, Ld1/M;->a(I)I

    move-result p1

    invoke-virtual {p2}, LX0/c;->d()Landroid/graphics/Insets;

    move-result-object p2

    invoke-static {v0, p1, p2}, Ld1/w;->l(Landroid/view/WindowInsets$Builder;ILandroid/graphics/Insets;)V

    return-void
.end method
