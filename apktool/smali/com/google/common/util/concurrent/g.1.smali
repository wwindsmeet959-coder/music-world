.class public final Lcom/google/common/util/concurrent/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final d:Lcom/google/common/util/concurrent/q;

.field public final e:Lcom/google/common/util/concurrent/A;


# direct methods
.method public constructor <init>(Lcom/google/common/util/concurrent/q;Lcom/google/common/util/concurrent/A;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/common/util/concurrent/g;->d:Lcom/google/common/util/concurrent/q;

    iput-object p2, p0, Lcom/google/common/util/concurrent/g;->e:Lcom/google/common/util/concurrent/A;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/google/common/util/concurrent/g;->d:Lcom/google/common/util/concurrent/q;

    invoke-static {v0}, Lcom/google/common/util/concurrent/q;->access$300(Lcom/google/common/util/concurrent/q;)Ljava/lang/Object;

    move-result-object v1

    if-eq v1, p0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/google/common/util/concurrent/g;->e:Lcom/google/common/util/concurrent/A;

    invoke-static {v1}, Lcom/google/common/util/concurrent/q;->access$400(Lcom/google/common/util/concurrent/A;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {}, Lcom/google/common/util/concurrent/q;->access$200()Lcom/google/common/util/concurrent/a;

    move-result-object v2

    invoke-virtual {v2, v0, p0, v1}, Lcom/google/common/util/concurrent/a;->b(Lcom/google/common/util/concurrent/q;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/google/common/util/concurrent/q;->access$500(Lcom/google/common/util/concurrent/q;Z)V

    :cond_1
    return-void
.end method
