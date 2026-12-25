.class public final Landroidx/datastore/preferences/protobuf/V;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Landroidx/datastore/preferences/protobuf/V;


# instance fields
.field public final a:Landroidx/datastore/preferences/protobuf/G;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/datastore/preferences/protobuf/V;

    invoke-direct {v0}, Landroidx/datastore/preferences/protobuf/V;-><init>()V

    sput-object v0, Landroidx/datastore/preferences/protobuf/V;->c:Landroidx/datastore/preferences/protobuf/V;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Landroidx/datastore/preferences/protobuf/V;->b:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v0, Landroidx/datastore/preferences/protobuf/G;

    invoke-direct {v0}, Landroidx/datastore/preferences/protobuf/G;-><init>()V

    iput-object v0, p0, Landroidx/datastore/preferences/protobuf/V;->a:Landroidx/datastore/preferences/protobuf/G;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/Y;
    .locals 9

    const-string v0, "messageType"

    invoke-static {v0, p1}, Landroidx/datastore/preferences/protobuf/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/V;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/datastore/preferences/protobuf/Y;

    if-nez v1, :cond_9

    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/V;->a:Landroidx/datastore/preferences/protobuf/G;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Landroidx/datastore/preferences/protobuf/Z;->a:Ljava/lang/Class;

    const-class v2, Landroidx/datastore/preferences/protobuf/u;

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-nez v3, :cond_1

    sget-object v3, Landroidx/datastore/preferences/protobuf/Z;->a:Ljava/lang/Class;

    if-eqz v3, :cond_1

    invoke-virtual {v3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Message classes must extend GeneratedMessageV3 or GeneratedMessageLite"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iget-object v1, v1, Landroidx/datastore/preferences/protobuf/G;->a:Ljava/lang/Object;

    check-cast v1, Landroidx/datastore/preferences/protobuf/F;

    invoke-virtual {v1, p1}, Landroidx/datastore/preferences/protobuf/F;->a(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/X;

    move-result-object v3

    iget v1, v3, Landroidx/datastore/preferences/protobuf/X;->d:I

    const/4 v4, 0x2

    and-int/2addr v1, v4

    const-string v5, "Protobuf runtime is not correctly loaded."

    if-ne v1, v4, :cond_4

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    iget-object v2, v3, Landroidx/datastore/preferences/protobuf/X;->a:Landroidx/datastore/preferences/protobuf/u;

    if-eqz v1, :cond_2

    sget-object v1, Landroidx/datastore/preferences/protobuf/Z;->d:Landroidx/datastore/preferences/protobuf/j0;

    sget-object v3, Landroidx/datastore/preferences/protobuf/o;->a:Landroidx/datastore/preferences/protobuf/n;

    new-instance v4, Landroidx/datastore/preferences/protobuf/P;

    invoke-direct {v4, v1, v3, v2}, Landroidx/datastore/preferences/protobuf/P;-><init>(Landroidx/datastore/preferences/protobuf/j0;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/u;)V

    :goto_1
    move-object v1, v4

    goto :goto_2

    :cond_2
    sget-object v1, Landroidx/datastore/preferences/protobuf/Z;->b:Landroidx/datastore/preferences/protobuf/j0;

    sget-object v3, Landroidx/datastore/preferences/protobuf/o;->b:Landroidx/datastore/preferences/protobuf/n;

    if-eqz v3, :cond_3

    new-instance v4, Landroidx/datastore/preferences/protobuf/P;

    invoke-direct {v4, v1, v3, v2}, Landroidx/datastore/preferences/protobuf/P;-><init>(Landroidx/datastore/preferences/protobuf/j0;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/u;)V

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_6

    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/X;->d()I

    move-result v1

    if-ne v1, v2, :cond_5

    sget-object v4, Landroidx/datastore/preferences/protobuf/S;->b:Landroidx/datastore/preferences/protobuf/Q;

    sget-object v5, Landroidx/datastore/preferences/protobuf/E;->b:Landroidx/datastore/preferences/protobuf/D;

    sget-object v6, Landroidx/datastore/preferences/protobuf/Z;->d:Landroidx/datastore/preferences/protobuf/j0;

    sget-object v7, Landroidx/datastore/preferences/protobuf/o;->a:Landroidx/datastore/preferences/protobuf/n;

    sget-object v8, Landroidx/datastore/preferences/protobuf/L;->b:Landroidx/datastore/preferences/protobuf/K;

    invoke-static/range {v3 .. v8}, Landroidx/datastore/preferences/protobuf/O;->z(Landroidx/datastore/preferences/protobuf/X;Landroidx/datastore/preferences/protobuf/Q;Landroidx/datastore/preferences/protobuf/E;Landroidx/datastore/preferences/protobuf/j0;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/K;)Landroidx/datastore/preferences/protobuf/O;

    move-result-object v1

    goto :goto_2

    :cond_5
    sget-object v4, Landroidx/datastore/preferences/protobuf/S;->b:Landroidx/datastore/preferences/protobuf/Q;

    sget-object v5, Landroidx/datastore/preferences/protobuf/E;->b:Landroidx/datastore/preferences/protobuf/D;

    sget-object v6, Landroidx/datastore/preferences/protobuf/Z;->d:Landroidx/datastore/preferences/protobuf/j0;

    sget-object v8, Landroidx/datastore/preferences/protobuf/L;->b:Landroidx/datastore/preferences/protobuf/K;

    const/4 v7, 0x0

    invoke-static/range {v3 .. v8}, Landroidx/datastore/preferences/protobuf/O;->z(Landroidx/datastore/preferences/protobuf/X;Landroidx/datastore/preferences/protobuf/Q;Landroidx/datastore/preferences/protobuf/E;Landroidx/datastore/preferences/protobuf/j0;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/K;)Landroidx/datastore/preferences/protobuf/O;

    move-result-object v1

    goto :goto_2

    :cond_6
    invoke-virtual {v3}, Landroidx/datastore/preferences/protobuf/X;->d()I

    move-result v1

    if-ne v1, v2, :cond_8

    sget-object v4, Landroidx/datastore/preferences/protobuf/S;->a:Landroidx/datastore/preferences/protobuf/Q;

    sget-object v1, Landroidx/datastore/preferences/protobuf/E;->a:Landroidx/datastore/preferences/protobuf/C;

    sget-object v6, Landroidx/datastore/preferences/protobuf/Z;->b:Landroidx/datastore/preferences/protobuf/j0;

    sget-object v7, Landroidx/datastore/preferences/protobuf/o;->b:Landroidx/datastore/preferences/protobuf/n;

    if-eqz v7, :cond_7

    sget-object v8, Landroidx/datastore/preferences/protobuf/L;->a:Landroidx/datastore/preferences/protobuf/K;

    move-object v5, v1

    invoke-static/range {v3 .. v8}, Landroidx/datastore/preferences/protobuf/O;->z(Landroidx/datastore/preferences/protobuf/X;Landroidx/datastore/preferences/protobuf/Q;Landroidx/datastore/preferences/protobuf/E;Landroidx/datastore/preferences/protobuf/j0;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/K;)Landroidx/datastore/preferences/protobuf/O;

    move-result-object v1

    goto :goto_2

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    sget-object v4, Landroidx/datastore/preferences/protobuf/S;->a:Landroidx/datastore/preferences/protobuf/Q;

    sget-object v5, Landroidx/datastore/preferences/protobuf/E;->a:Landroidx/datastore/preferences/protobuf/C;

    sget-object v6, Landroidx/datastore/preferences/protobuf/Z;->c:Landroidx/datastore/preferences/protobuf/j0;

    sget-object v8, Landroidx/datastore/preferences/protobuf/L;->a:Landroidx/datastore/preferences/protobuf/K;

    const/4 v7, 0x0

    invoke-static/range {v3 .. v8}, Landroidx/datastore/preferences/protobuf/O;->z(Landroidx/datastore/preferences/protobuf/X;Landroidx/datastore/preferences/protobuf/Q;Landroidx/datastore/preferences/protobuf/E;Landroidx/datastore/preferences/protobuf/j0;Landroidx/datastore/preferences/protobuf/n;Landroidx/datastore/preferences/protobuf/K;)Landroidx/datastore/preferences/protobuf/O;

    move-result-object v1

    :goto_2
    invoke-virtual {v0, p1, v1}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/datastore/preferences/protobuf/Y;

    if-eqz p1, :cond_9

    move-object v1, p1

    :cond_9
    return-object v1
.end method
