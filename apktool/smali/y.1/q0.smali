.class public abstract Ly/q0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "H"

    const/16 v1, 0xa

    invoke-static {v1, v0}, LN2/v;->p0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Ly/q0;->a:Ljava/lang/String;

    return-void
.end method

.method public static final a(LD0/J;LP0/b;LI0/k;Ljava/lang/String;I)J
    .locals 9

    sget-object v6, Lr2/t;->d:Lr2/t;

    const/16 v0, 0xf

    const/4 v1, 0x0

    invoke-static {v1, v1, v0}, Lp3/l;->e(III)J

    move-result-wide v2

    const/16 v8, 0x40

    move-object v0, p3

    move-object v1, p0

    move-object v4, p1

    move-object v5, p2

    move v7, p4

    invoke-static/range {v0 .. v8}, Landroid/support/v4/media/session/b;->g(Ljava/lang/String;LD0/J;JLP0/b;LI0/k;Lr2/t;II)LD0/b;

    move-result-object p0

    iget-object p1, p0, LD0/b;->a:LL0/d;

    invoke-virtual {p1}, LL0/d;->a()F

    move-result p1

    invoke-static {p1}, Ly/X;->n(F)I

    move-result p1

    invoke-virtual {p0}, LD0/b;->b()F

    move-result p0

    invoke-static {p0}, Ly/X;->n(F)I

    move-result p0

    invoke-static {p1, p0}, Lp3/d;->f(II)J

    move-result-wide p0

    return-wide p0
.end method

.method public static synthetic b(LD0/J;LP0/b;LI0/k;)J
    .locals 2

    const/4 v0, 0x1

    sget-object v1, Ly/q0;->a:Ljava/lang/String;

    invoke-static {p0, p1, p2, v1, v0}, Ly/q0;->a(LD0/J;LP0/b;LI0/k;Ljava/lang/String;I)J

    move-result-wide p0

    return-wide p0
.end method
