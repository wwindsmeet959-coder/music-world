.class public final Lv0/q0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LA/H;

.field public final b:Lp/K;

.field public final c:Ljava/lang/Object;

.field public final d:LL/d;

.field public e:Z


# direct methods
.method public constructor <init>(LA/H;Lp/K;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/q0;->a:LA/H;

    iput-object p2, p0, Lv0/q0;->b:Lp/K;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/q0;->c:Ljava/lang/Object;

    new-instance p1, LL/d;

    const/16 p2, 0x10

    new-array p2, p2, [Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p2}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, Lv0/q0;->d:LL/d;

    return-void
.end method
