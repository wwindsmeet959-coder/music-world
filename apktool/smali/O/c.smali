.class public LO/c;
.super Lr2/e;
.source "SourceFile"


# static fields
.field public static final f:LO/c;


# instance fields
.field public final d:LO/m;

.field public final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LO/c;

    sget-object v1, LO/m;->e:LO/m;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LO/c;-><init>(LO/m;I)V

    sput-object v0, LO/c;->f:LO/c;

    return-void
.end method

.method public constructor <init>(LO/m;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO/c;->d:LO/m;

    iput p2, p0, LO/c;->e:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LP/a;)LO/c;
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    iget-object v2, p0, LO/c;->d:LO/m;

    invoke-virtual {v2, v1, v0, p1, p2}, LO/m;->u(IILjava/lang/Object;Ljava/lang/Object;)LN1/h;

    move-result-object p1

    if-nez p1, :cond_1

    return-object p0

    :cond_1
    new-instance p2, LO/c;

    iget-object v0, p1, LN1/h;->f:Ljava/lang/Object;

    check-cast v0, LO/m;

    iget v1, p0, LO/c;->e:I

    iget p1, p1, LN1/h;->e:I

    add-int/2addr v1, p1

    invoke-direct {p2, v0, v1}, LO/c;-><init>(LO/m;I)V

    return-object p2
.end method

.method public containsKey(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    iget-object v2, p0, LO/c;->d:LO/m;

    invoke-virtual {v2, v1, v0, p1}, LO/m;->d(IILjava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    iget-object v2, p0, LO/c;->d:LO/m;

    invoke-virtual {v2, v1, v0, p1}, LO/m;->g(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
