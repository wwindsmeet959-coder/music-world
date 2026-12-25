.class public final LZ1/f0;
.super LZ1/T;
.source "SourceFile"


# instance fields
.field public final e:LZ1/Z;


# direct methods
.method public constructor <init>(LZ1/Z;)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    iput-object p1, p0, LZ1/f0;->e:LZ1/Z;

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Ljava/util/Map$Entry;

    if-eqz v0, :cond_0

    check-cast p1, Ljava/util/Map$Entry;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    iget-object v1, p0, LZ1/f0;->e:LZ1/Z;

    invoke-virtual {v1, v0, p1}, LZ1/u;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final l()LZ1/O0;
    .locals 2

    iget-object v0, p0, LZ1/f0;->e:LZ1/Z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LZ1/d0;

    invoke-direct {v1, v0}, LZ1/d0;-><init>(LZ1/Z;)V

    return-object v1
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, LZ1/f0;->e:LZ1/Z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method
