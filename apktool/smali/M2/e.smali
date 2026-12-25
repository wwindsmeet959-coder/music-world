.class public final LM2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/j;
.implements LM2/d;


# static fields
.field public static final a:LM2/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LM2/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LM2/e;->a:LM2/e;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(I)LM2/j;
    .locals 0

    sget-object p1, LM2/e;->a:LM2/e;

    return-object p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    sget-object v0, Lr2/s;->d:Lr2/s;

    return-object v0
.end method
