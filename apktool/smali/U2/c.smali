.class public abstract LU2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[Lu2/d;

.field public static final b:LV2/u;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    const/4 v0, 0x0

    new-array v0, v0, [Lu2/d;

    sput-object v0, LU2/c;->a:[Lu2/d;

    new-instance v0, LV2/u;

    const-string v1, "NULL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LU2/c;->b:LV2/u;

    return-void
.end method

.method public static final a(Lu2/i;Ljava/lang/Object;Ljava/lang/Object;LD2/e;Lu2/d;)Ljava/lang/Object;
    .locals 2

    invoke-static {p0, p2}, LV2/a;->n(Lu2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    :try_start_0
    new-instance v0, LU2/y;

    invoke-direct {v0, p4, p0}, LU2/y;-><init>(Lu2/d;Lu2/i;)V

    instance-of v1, p3, Lw2/a;

    if-nez v1, :cond_0

    invoke-static {p3, p1, v0}, Ld1/S;->t(LD2/e;Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 v1, 0x2

    invoke-static {v1, p3}, LE2/A;->d(ILjava/lang/Object;)V

    invoke-interface {p3, p1, v0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-static {p0, p2}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    sget-object p0, Lv2/a;->d:Lv2/a;

    if-ne p1, p0, :cond_1

    const-string p0, "frame"

    invoke-static {p0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_1
    return-object p1

    :goto_1
    invoke-static {p0, p2}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    throw p1
.end method
