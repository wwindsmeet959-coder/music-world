.class public final Ld/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public final b:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public c:LE2/j;

.field public final synthetic d:LJ/c0;


# direct methods
.method public constructor <init>(ZLJ/c0;)V
    .locals 0

    iput-object p2, p0, Ld/e;->d:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Ld/e;->a:Z

    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, Ld/e;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    return-void
.end method
