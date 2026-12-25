.class public final LI0/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# static fields
.field public static final e:LI0/y;

.field public static final f:LI0/y;

.field public static final g:LI0/y;

.field public static final h:LI0/y;

.field public static final i:LI0/y;

.field public static final j:LI0/y;

.field public static final k:LI0/y;


# instance fields
.field public final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, LI0/y;

    const/16 v1, 0x64

    invoke-direct {v0, v1}, LI0/y;-><init>(I)V

    new-instance v1, LI0/y;

    const/16 v2, 0xc8

    invoke-direct {v1, v2}, LI0/y;-><init>(I)V

    new-instance v2, LI0/y;

    const/16 v3, 0x12c

    invoke-direct {v2, v3}, LI0/y;-><init>(I)V

    new-instance v3, LI0/y;

    const/16 v4, 0x190

    invoke-direct {v3, v4}, LI0/y;-><init>(I)V

    sput-object v3, LI0/y;->e:LI0/y;

    new-instance v4, LI0/y;

    const/16 v5, 0x1f4

    invoke-direct {v4, v5}, LI0/y;-><init>(I)V

    sput-object v4, LI0/y;->f:LI0/y;

    new-instance v5, LI0/y;

    const/16 v6, 0x258

    invoke-direct {v5, v6}, LI0/y;-><init>(I)V

    sput-object v5, LI0/y;->g:LI0/y;

    new-instance v6, LI0/y;

    const/16 v7, 0x2bc

    invoke-direct {v6, v7}, LI0/y;-><init>(I)V

    new-instance v7, LI0/y;

    const/16 v8, 0x320

    invoke-direct {v7, v8}, LI0/y;-><init>(I)V

    new-instance v8, LI0/y;

    const/16 v9, 0x384

    invoke-direct {v8, v9}, LI0/y;-><init>(I)V

    sput-object v3, LI0/y;->h:LI0/y;

    sput-object v4, LI0/y;->i:LI0/y;

    sput-object v5, LI0/y;->j:LI0/y;

    sput-object v6, LI0/y;->k:LI0/y;

    filled-new-array/range {v0 .. v8}, [LI0/y;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LI0/y;->d:I

    const/4 v0, 0x1

    if-gt v0, p1, :cond_0

    const/16 v0, 0x3e9

    if-ge p1, v0, :cond_0

    return-void

    :cond_0
    const-string v0, "Font weight can be in range [1, 1000]. Current value: "

    invoke-static {p1, v0}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a(LI0/y;)I
    .locals 1

    iget v0, p0, LI0/y;->d:I

    iget p1, p1, LI0/y;->d:I

    invoke-static {v0, p1}, LE2/l;->f(II)I

    move-result p1

    return p1
.end method

.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, LI0/y;

    invoke-virtual {p0, p1}, LI0/y;->a(LI0/y;)I

    move-result p1

    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LI0/y;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LI0/y;

    iget p1, p1, LI0/y;->d:I

    iget v1, p0, LI0/y;->d:I

    if-eq v1, p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 1

    iget v0, p0, LI0/y;->d:I

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "FontWeight(weight="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LI0/y;->d:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, LB/j;->l(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
