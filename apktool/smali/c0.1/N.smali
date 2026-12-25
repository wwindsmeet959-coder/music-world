.class public abstract Lc0/N;
.super Lc0/p;
.source "SourceFile"


# instance fields
.field public e:Landroid/graphics/Shader;

.field public f:J


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, Lc0/N;->f:J

    return-void
.end method


# virtual methods
.method public abstract M(J)Landroid/graphics/Shader;
.end method

.method public final l(FJLT2/I;)V
    .locals 3

    iget-object v0, p0, Lc0/N;->e:Landroid/graphics/Shader;

    if-eqz v0, :cond_0

    iget-wide v1, p0, Lc0/N;->f:J

    invoke-static {v1, v2, p2, p3}, Lb0/f;->a(JJ)Z

    move-result v1

    if-nez v1, :cond_2

    :cond_0
    invoke-static {p2, p3}, Lb0/f;->f(J)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-object v0, p0, Lc0/N;->e:Landroid/graphics/Shader;

    const-wide p2, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide p2, p0, Lc0/N;->f:J

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p2, p3}, Lc0/N;->M(J)Landroid/graphics/Shader;

    move-result-object v0

    iput-object v0, p0, Lc0/N;->e:Landroid/graphics/Shader;

    iput-wide p2, p0, Lc0/N;->f:J

    :cond_2
    :goto_0
    iget-object p2, p4, LT2/I;->b:Ljava/lang/Object;

    check-cast p2, Landroid/graphics/Paint;

    invoke-virtual {p2}, Landroid/graphics/Paint;->getColor()I

    move-result p2

    invoke-static {p2}, Lc0/p;->c(I)J

    move-result-wide p2

    sget-wide v1, Lc0/u;->b:J

    invoke-static {p2, p3, v1, v2}, Lc0/u;->d(JJ)Z

    move-result p2

    if-nez p2, :cond_3

    invoke-virtual {p4, v1, v2}, LT2/I;->e(J)V

    :cond_3
    iget-object p2, p4, LT2/I;->c:Ljava/lang/Object;

    check-cast p2, Landroid/graphics/Shader;

    invoke-static {p2, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_4

    invoke-virtual {p4, v0}, LT2/I;->h(Landroid/graphics/Shader;)V

    :cond_4
    iget-object p2, p4, LT2/I;->b:Ljava/lang/Object;

    check-cast p2, Landroid/graphics/Paint;

    invoke-virtual {p2}, Landroid/graphics/Paint;->getAlpha()I

    move-result p2

    int-to-float p2, p2

    const/high16 p3, 0x437f0000    # 255.0f

    div-float/2addr p2, p3

    cmpg-float p2, p2, p1

    if-nez p2, :cond_5

    goto :goto_1

    :cond_5
    invoke-virtual {p4, p1}, LT2/I;->c(F)V

    :goto_1
    return-void
.end method
