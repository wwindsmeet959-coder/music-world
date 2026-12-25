.class public final Lj/b;
.super Ld1/S;
.source "SourceFile"


# static fields
.field public static volatile b:Lj/b;

.field public static final c:Lj/a;


# instance fields
.field public final a:Lj/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lj/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lj/b;->c:Lj/a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lj/d;

    invoke-direct {v0}, Lj/d;-><init>()V

    iput-object v0, p0, Lj/b;->a:Lj/d;

    return-void
.end method

.method public static u()Lj/b;
    .locals 2

    sget-object v0, Lj/b;->b:Lj/b;

    if-eqz v0, :cond_0

    sget-object v0, Lj/b;->b:Lj/b;

    return-object v0

    :cond_0
    const-class v0, Lj/b;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lj/b;->b:Lj/b;

    if-nez v1, :cond_1

    new-instance v1, Lj/b;

    invoke-direct {v1}, Lj/b;-><init>()V

    sput-object v1, Lj/b;->b:Lj/b;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v0, Lj/b;->b:Lj/b;

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method
