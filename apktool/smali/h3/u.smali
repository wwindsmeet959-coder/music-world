.class public final Lh3/u;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lh3/o;

.field public final b:Ljava/lang/String;

.field public final c:Lh3/m;

.field public final d:LF0/f;

.field public final e:Ljava/util/Map;

.field public f:Lh3/c;


# direct methods
.method public constructor <init>(Lh3/o;Ljava/lang/String;Lh3/m;LF0/f;Ljava/util/Map;)V
    .locals 1

    const-string v0, "url"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "method"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh3/u;->a:Lh3/o;

    iput-object p2, p0, Lh3/u;->b:Ljava/lang/String;

    iput-object p3, p0, Lh3/u;->c:Lh3/m;

    iput-object p4, p0, Lh3/u;->d:LF0/f;

    iput-object p5, p0, Lh3/u;->e:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final a()Lh3/c;
    .locals 1

    iget-object v0, p0, Lh3/u;->f:Lh3/c;

    if-nez v0, :cond_0

    sget-object v0, Lh3/c;->n:Lh3/c;

    iget-object v0, p0, Lh3/u;->c:Lh3/m;

    invoke-static {v0}, Ld1/d;->m(Lh3/m;)Lh3/c;

    move-result-object v0

    iput-object v0, p0, Lh3/u;->f:Lh3/c;

    :cond_0
    return-object v0
.end method

.method public final b()LD0/p;
    .locals 3

    new-instance v0, LD0/p;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v1, v0, LD0/p;->d:Ljava/lang/Object;

    iget-object v1, p0, Lh3/u;->a:Lh3/o;

    iput-object v1, v0, LD0/p;->e:Ljava/lang/Object;

    iget-object v1, p0, Lh3/u;->b:Ljava/lang/String;

    iput-object v1, v0, LD0/p;->f:Ljava/lang/Object;

    iget-object v1, p0, Lh3/u;->d:LF0/f;

    iput-object v1, v0, LD0/p;->h:Ljava/lang/Object;

    iget-object v1, p0, Lh3/u;->e:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    goto :goto_0

    :cond_0
    invoke-static {v1}, Lr2/x;->t(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v1

    :goto_0
    iput-object v1, v0, LD0/p;->d:Ljava/lang/Object;

    iget-object v1, p0, Lh3/u;->c:Lh3/m;

    invoke-virtual {v1}, Lh3/m;->h()LE2/z;

    move-result-object v1

    iput-object v1, v0, LD0/p;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Request{method="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lh3/u;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", url="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lh3/u;->a:Lh3/o;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lh3/u;->c:Lh3/m;

    invoke-virtual {v1}, Lh3/m;->size()I

    move-result v2

    if-eqz v2, :cond_3

    const-string v2, ", headers=["

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v2, 0x1

    if-ltz v2, :cond_1

    check-cast v3, Lq2/i;

    iget-object v5, v3, Lq2/i;->d:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v3, v3, Lq2/i;->e:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    if-lez v2, :cond_0

    const-string v2, ", "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x3a

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move v2, v4

    goto :goto_0

    :cond_1
    invoke-static {}, Lr2/m;->x()V

    const/4 v0, 0x0

    throw v0

    :cond_2
    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_3
    iget-object v1, p0, Lh3/u;->e:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_4

    const-string v2, ", tags="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_4
    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "StringBuilder().apply(builderAction).toString()"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method
