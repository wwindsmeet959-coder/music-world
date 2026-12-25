.class public abstract Lu3/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lu3/v;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    :try_start_0
    const-string v0, "java.nio.file.Files"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    new-instance v0, Lu3/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    new-instance v0, Lu3/v;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :goto_0
    sput-object v0, Lu3/o;->a:Lu3/v;

    sget-object v0, Lu3/z;->e:Ljava/lang/String;

    const-string v0, "java.io.tmpdir"

    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "getProperty(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lu1/c;->h(Ljava/lang/String;Z)Lu3/z;

    new-instance v0, Lv3/f;

    const-class v1, Lv3/f;

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    const-string v2, "getClassLoader(...)"

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Lv3/f;-><init>(Ljava/lang/ClassLoader;)V

    return-void
.end method


# virtual methods
.method public final a(Lu3/z;)V
    .locals 2

    new-instance v0, Lr2/j;

    invoke-direct {v0}, Lr2/j;-><init>()V

    :goto_0
    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, Lu3/o;->e(Lu3/z;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0, p1}, Lr2/j;->addFirst(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lu3/z;->c()Lu3/z;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu3/z;

    const-string v1, "dir"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lu3/o;->b(Lu3/z;)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method public abstract b(Lu3/z;)V
.end method

.method public abstract c(Lu3/z;)V
.end method

.method public final d(Lu3/z;)V
    .locals 1

    const-string v0, "path"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Lu3/o;->c(Lu3/z;)V

    return-void
.end method

.method public final e(Lu3/z;)Z
    .locals 1

    const-string v0, "path"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Lu3/o;->h(Lu3/z;)Lu3/n;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public abstract f(Lu3/z;)Ljava/util/List;
.end method

.method public final g(Lu3/z;)Lu3/n;
    .locals 3

    const-string v0, "path"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Lu3/o;->h(Lu3/z;)Lu3/n;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/io/FileNotFoundException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "no such file: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public abstract h(Lu3/z;)Lu3/n;
.end method

.method public abstract i(Lu3/z;)Lu3/u;
.end method

.method public abstract j(Lu3/z;)Lu3/H;
.end method

.method public abstract k(Lu3/z;)Lu3/J;
.end method
