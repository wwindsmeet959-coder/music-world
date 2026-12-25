.class public final Lo/P;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicReference;

.field public final b:LY2/c;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lo/P;->a:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-static {}, LY2/d;->a()LY2/c;

    move-result-object v0

    iput-object v0, p0, Lo/P;->b:LY2/c;

    return-void
.end method

.method public static a(Lo/P;LD2/c;Lu2/d;)Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lo/O;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v2, p0, p1, v1}, Lo/O;-><init>(ILo/P;LD2/c;Lu2/d;)V

    invoke-static {v0, p2}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
