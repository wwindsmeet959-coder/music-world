.class public final Lv0/F0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu0/g0;


# instance fields
.field public final d:I

.field public final e:Ljava/util/ArrayList;

.field public f:Ljava/lang/Float;

.field public g:Ljava/lang/Float;

.field public h:LB0/g;

.field public i:LB0/g;


# direct methods
.method public constructor <init>(ILjava/util/ArrayList;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lv0/F0;->d:I

    iput-object p2, p0, Lv0/F0;->e:Ljava/util/ArrayList;

    const/4 p1, 0x0

    iput-object p1, p0, Lv0/F0;->f:Ljava/lang/Float;

    iput-object p1, p0, Lv0/F0;->g:Ljava/lang/Float;

    iput-object p1, p0, Lv0/F0;->h:LB0/g;

    iput-object p1, p0, Lv0/F0;->i:LB0/g;

    return-void
.end method


# virtual methods
.method public final F()Z
    .locals 1

    iget-object v0, p0, Lv0/F0;->e:Ljava/util/ArrayList;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method
