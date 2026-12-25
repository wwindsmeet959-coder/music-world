.class public final LN0/b;
.super Landroid/text/style/CharacterStyle;
.source "SourceFile"

# interfaces
.implements Landroid/text/style/UpdateAppearance;


# instance fields
.field public final a:Lc0/N;

.field public final b:F

.field public final c:LJ/j0;

.field public final d:LJ/G;


# direct methods
.method public constructor <init>(Lc0/N;F)V
    .locals 2

    invoke-direct {p0}, Landroid/text/style/CharacterStyle;-><init>()V

    iput-object p1, p0, LN0/b;->a:Lc0/N;

    iput p2, p0, LN0/b;->b:F

    new-instance p1, Lb0/f;

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-direct {p1, v0, v1}, Lb0/f;-><init>(J)V

    sget-object p2, LJ/W;->i:LJ/W;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LN0/b;->c:LJ/j0;

    new-instance p1, LA/z;

    const/16 p2, 0xd

    invoke-direct {p1, p2, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-static {p1}, LJ/d;->F(LD2/a;)LJ/G;

    move-result-object p1

    iput-object p1, p0, LN0/b;->d:LJ/G;

    return-void
.end method


# virtual methods
.method public final updateDrawState(Landroid/text/TextPaint;)V
    .locals 1

    iget v0, p0, LN0/b;->b:F

    invoke-static {p1, v0}, LL0/k;->b(Landroid/text/TextPaint;F)V

    iget-object v0, p0, LN0/b;->d:LJ/G;

    invoke-virtual {v0}, LJ/G;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Shader;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    return-void
.end method
