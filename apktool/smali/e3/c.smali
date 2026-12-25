.class public abstract Le3/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Le3/b;


# instance fields
.field public final a:Le3/h;

.field public final b:LI0/E;

.field public final c:LA/G;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    new-instance v0, Le3/b;

    new-instance v1, Le3/h;

    sget-object v17, Le3/a;->e:Le3/a;

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const-string v8, "    "

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v11, "type"

    const/4 v12, 0x0

    const/4 v13, 0x1

    const/4 v14, 0x0

    move-object/from16 v18, v1

    invoke-direct/range {v1 .. v17}, Le3/h;-><init>(ZZZZZZLjava/lang/String;ZZLjava/lang/String;ZZZZZLe3/a;)V

    sget-object v1, Lg3/a;->a:LI0/E;

    move-object/from16 v2, v18

    invoke-direct {v0, v2, v1}, Le3/c;-><init>(Le3/h;LI0/E;)V

    sput-object v0, Le3/c;->d:Le3/b;

    return-void
.end method

.method public constructor <init>(Le3/h;LI0/E;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/c;->a:Le3/h;

    iput-object p2, p0, Le3/c;->b:LI0/E;

    new-instance p1, LA/G;

    const/16 p2, 0x1a

    invoke-direct {p1, p2}, LA/G;-><init>(I)V

    iput-object p1, p0, Le3/c;->c:LA/G;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;
    .locals 3

    const-string v0, "deserializer"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "string"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "json"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "source"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Le3/c;->a:Le3/h;

    iget-boolean v0, v0, Le3/h;->o:Z

    if-nez v0, :cond_0

    new-instance v0, Lf3/t;

    invoke-direct {v0, p1}, Lf3/t;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    new-instance v0, Lf3/u;

    invoke-direct {v0, p1}, Lf3/t;-><init>(Ljava/lang/String;)V

    :goto_0
    new-instance p1, Lf3/q;

    sget-object v1, Lf3/w;->f:Lf3/w;

    invoke-interface {p2}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v2

    invoke-direct {p1, p0, v1, v0, v2}, Lf3/q;-><init>(Le3/c;Lf3/w;Lf3/t;Lkotlinx/serialization/descriptors/SerialDescriptor;)V

    invoke-virtual {p1, p2}, Lf3/q;->f(Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0}, Lf3/t;->e()B

    move-result p2

    const/16 v1, 0xa

    if-ne p2, v1, :cond_1

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Expected EOF after parsing, but had "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p2, v0, Lf3/t;->a:I

    add-int/lit8 p2, p2, -0x1

    iget-object v1, v0, Lf3/t;->e:Ljava/lang/String;

    invoke-virtual {v1, p2}, Ljava/lang/String;->charAt(I)C

    move-result p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p2, " instead"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    const/4 v1, 0x6

    const/4 v2, 0x0

    invoke-static {v0, p1, p2, v2, v1}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v2
.end method

.method public final b(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/String;
    .locals 5

    const-string v0, "serializer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, LN1/h;

    const/4 v1, 0x4

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LN1/h;-><init>(IZ)V

    sget-object v1, Lf3/b;->c:Lf3/b;

    monitor-enter v1

    :try_start_0
    iget-object v2, v1, Landroidx/datastore/preferences/protobuf/j;->b:Ljava/lang/Object;

    check-cast v2, Lr2/j;

    invoke-virtual {v2}, Lr2/j;->isEmpty()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    move-object v2, v4

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Lr2/j;->removeLast()Ljava/lang/Object;

    move-result-object v2

    :goto_0
    check-cast v2, [C

    if-eqz v2, :cond_1

    iget v3, v1, Landroidx/datastore/preferences/protobuf/j;->a:I

    array-length v4, v2

    sub-int/2addr v3, v4

    iput v3, v1, Landroidx/datastore/preferences/protobuf/j;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v4, v2

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    monitor-exit v1

    if-nez v4, :cond_2

    const/16 v1, 0x80

    new-array v4, v1, [C

    :cond_2
    iput-object v4, v0, LN1/h;->f:Ljava/lang/Object;

    :try_start_1
    invoke-static {p0, v0, p1, p2}, Lf3/l;->g(Le3/c;LN1/h;Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)V

    invoke-virtual {v0}, LN1/h;->toString()Ljava/lang/String;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {v0}, LN1/h;->j()V

    return-object p1

    :catchall_1
    move-exception p1

    invoke-virtual {v0}, LN1/h;->j()V

    throw p1

    :goto_2
    monitor-exit v1

    throw p1
.end method
