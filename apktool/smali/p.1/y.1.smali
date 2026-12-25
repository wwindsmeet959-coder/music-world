.class public abstract Lp/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:LV/q;

.field public static final c:LV/q;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x1e

    int-to-float v0, v0

    sput v0, Lp/y;->a:F

    sget-object v0, LV/n;->a:LV/n;

    new-instance v1, Lp/n0;

    const/4 v2, 0x3

    invoke-direct {v1, v2}, Lp/n0;-><init>(I)V

    invoke-static {v0, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    sput-object v1, Lp/y;->b:LV/q;

    new-instance v1, Lp/n0;

    const/4 v2, 0x4

    invoke-direct {v1, v2}, Lp/n0;-><init>(I)V

    invoke-static {v0, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    sput-object v0, Lp/y;->c:LV/q;

    return-void
.end method
