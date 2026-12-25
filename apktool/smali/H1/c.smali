.class public final LH1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LH1/j;

.field public final b:LY2/i;


# direct methods
.method public constructor <init>(ILH1/j;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LH1/c;->a:LH1/j;

    sget p2, LY2/j;->a:I

    new-instance p2, LY2/i;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, LY2/h;-><init>(II)V

    iput-object p2, p0, LH1/c;->b:LY2/i;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    instance-of p1, p1, LH1/c;

    return p1
.end method

.method public final hashCode()I
    .locals 1

    const-class v0, LH1/c;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
