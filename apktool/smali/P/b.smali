.class public final LP/b;
.super Lr2/h;
.source "SourceFile"

# interfaces
.implements LM/b;


# static fields
.field public static final g:LP/b;


# instance fields
.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:LO/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LP/b;

    sget-object v1, LQ/b;->a:LQ/b;

    sget-object v2, LO/c;->f:LO/c;

    invoke-direct {v0, v1, v1, v2}, LP/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;LO/c;)V

    sput-object v0, LP/b;->g:LP/b;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;LO/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP/b;->d:Ljava/lang/Object;

    iput-object p2, p0, LP/b;->e:Ljava/lang/Object;

    iput-object p3, p0, LP/b;->f:LO/c;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, LP/b;->f:LO/c;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, v0, LO/c;->e:I

    return v0
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LP/b;->f:LO/c;

    invoke-virtual {v0, p1}, LO/c;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3

    new-instance v0, LM2/h;

    iget-object v1, p0, LP/b;->f:LO/c;

    iget-object v2, p0, LP/b;->d:Ljava/lang/Object;

    invoke-direct {v0, v2, v1}, LM2/h;-><init>(Ljava/lang/Object;Ljava/util/Map;)V

    return-object v0
.end method
