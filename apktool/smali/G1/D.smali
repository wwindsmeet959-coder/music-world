.class public abstract LG1/D;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:J

.field public static final b:LQ1/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x0

    invoke-static {v0, v0, v0, v0}, Lp3/l;->B(IIII)J

    move-result-wide v0

    sput-wide v0, LG1/D;->a:J

    sget-object v0, LQ1/g;->c:LQ1/g;

    new-instance v1, LQ1/e;

    invoke-direct {v1, v0}, LQ1/e;-><init>(LQ1/g;)V

    sput-object v1, LG1/D;->b:LQ1/e;

    return-void
.end method

.method public static final a(LP1/i;LJ/p;)LP1/i;
    .locals 4

    const v0, 0x40cd272a

    invoke-virtual {p1, v0}, LJ/p;->W(I)V

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    invoke-virtual {p1, v0}, LJ/p;->q(Z)V

    return-object p0

    :cond_0
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {p1, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    const v2, -0x4a382b91

    invoke-virtual {p1, v2}, LJ/p;->W(I)V

    invoke-virtual {p1, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p1, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_1

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v3, v2, :cond_2

    :cond_1
    new-instance v2, LP1/h;

    invoke-direct {v2, v1}, LP1/h;-><init>(Landroid/content/Context;)V

    iput-object p0, v2, LP1/h;->c:Ljava/lang/Object;

    invoke-virtual {v2}, LP1/h;->a()LP1/i;

    move-result-object v3

    invoke-virtual {p1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, LP1/i;

    invoke-virtual {p1, v0}, LJ/p;->q(Z)V

    invoke-virtual {p1, v0}, LJ/p;->q(Z)V

    return-object v3
.end method
