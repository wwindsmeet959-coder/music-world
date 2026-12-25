.class public abstract Ln/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo/S;

.field public static final b:Lo/S;

.field public static final c:Lo/S;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    sget-object v0, Lo/o0;->a:Lo/n0;

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/high16 v2, 0x43c80000    # 400.0f

    const/4 v3, 0x5

    invoke-static {v1, v2, v0, v3}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v0

    sput-object v0, Ln/q;->a:Lo/S;

    sget-object v0, Lo/t0;->a:Ljava/lang/Object;

    const/4 v0, 0x1

    invoke-static {v0, v0}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v3

    new-instance v5, LP0/h;

    invoke-direct {v5, v3, v4}, LP0/h;-><init>(J)V

    invoke-static {v1, v2, v5, v0}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v3

    sput-object v3, Ln/q;->b:Lo/S;

    invoke-static {v0, v0}, Lp3/d;->f(II)J

    move-result-wide v3

    new-instance v5, LP0/j;

    invoke-direct {v5, v3, v4}, LP0/j;-><init>(J)V

    invoke-static {v1, v2, v5, v0}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v0

    sput-object v0, Ln/q;->c:Lo/S;

    return-void
.end method

.method public static a(Lo/m0;I)Ln/v;
    .locals 9

    and-int/lit8 p1, p1, 0x1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const/4 p0, 0x5

    const/4 p1, 0x0

    const/high16 v1, 0x43c80000    # 400.0f

    invoke-static {v0, v1, p1, p0}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object p0

    :cond_0
    new-instance p1, Ln/v;

    new-instance v8, Ln/E;

    new-instance v2, Ln/x;

    invoke-direct {v2, v0, p0}, Ln/x;-><init>(FLo/z;)V

    const/4 v4, 0x0

    const/16 v7, 0x3e

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, v8

    invoke-direct/range {v1 .. v7}, Ln/E;-><init>(Ln/x;Ln/C;Ld1/d;ZLjava/util/LinkedHashMap;I)V

    invoke-direct {p1, v8}, Ln/v;-><init>(Ln/E;)V

    return-object p1
.end method
