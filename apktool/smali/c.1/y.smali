.class public final Lc/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc/c;


# instance fields
.field public final d:Ld/e;

.field public final synthetic e:Lc/z;


# direct methods
.method public constructor <init>(Lc/z;Ld/e;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "onBackPressedCallback"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Lc/y;->e:Lc/z;

    iput-object p2, p0, Lc/y;->d:Ld/e;

    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 4

    iget-object v0, p0, Lc/y;->e:Lc/z;

    iget-object v1, v0, Lc/z;->b:Lr2/j;

    iget-object v2, p0, Lc/y;->d:Ld/e;

    invoke-virtual {v1, v2}, Lr2/j;->remove(Ljava/lang/Object;)Z

    iget-object v1, v0, Lc/z;->c:Ld/e;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v3, v0, Lc/z;->c:Ld/e;

    :cond_0
    iget-object v0, v2, Ld/e;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, v2, Ld/e;->c:LE2/j;

    if-eqz v0, :cond_1

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    :cond_1
    iput-object v3, v2, Ld/e;->c:LE2/j;

    return-void
.end method
