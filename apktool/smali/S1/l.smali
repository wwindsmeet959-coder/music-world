.class public final synthetic LS1/l;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final l:LS1/l;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, LS1/l;

    const-string v4, "currentTimeMillis()J"

    const/4 v5, 0x0

    const/4 v1, 0x0

    const-class v2, Ljava/lang/System;

    const-string v3, "currentTimeMillis"

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LE2/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v6, LS1/l;->l:LS1/l;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method
